package br.com.nectweb.ecommercenw.services;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.googleapis.json.GoogleJsonError;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;

import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

@Service
public class GmailApiServices {
	
	private static final String EMAIL_SEND = "forcawebsuporte@gmail.com";
	
	@Autowired
    private SpringTemplateEngine templateEngine;
	
	private static Credential getCredentials(final NetHttpTransport httpTransport, GsonFactory jsFactory)
			throws IOException {
		GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(jsFactory, new InputStreamReader(
				GmailApiServices.class.getResourceAsStream("/credentials.json")));

		GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(httpTransport, jsFactory,
				clientSecrets, List.of(GmailScopes.GMAIL_SEND))
				.setDataStoreFactory(new FileDataStoreFactory(Paths.get("tokens").toFile())).setAccessType("offline")
				.build();

		LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
		return new AuthorizationCodeInstalledApp(flow, receiver).authorize("Enviar Emails");
	}

	public String sendEmail(String sender, String subject, Map<String, Object> variables) throws Exception {
		NetHttpTransport httpTransport = GoogleNetHttpTransport.newTrustedTransport();
		GsonFactory jsFactory = GsonFactory.getDefaultInstance();
		Gmail service = new Gmail.Builder(httpTransport, jsFactory, getCredentials(httpTransport, jsFactory))
				.setApplicationName("Enviar Emails").build();
		
		// Encode as MIME message
		Properties props = new Properties();
		Session session = Session.getDefaultInstance(props, null);
		MimeMessage email = new MimeMessage(session);
		email.setFrom(new InternetAddress(EMAIL_SEND));
		email.setRecipient(Message.RecipientType.TO, new InternetAddress(sender));
		email.setSubject(subject);
		
		Context context = new Context();
        context.setVariables(variables);
        String htmlContent = templateEngine.process("emailPayment", context);
		
		email.setContent(htmlContent, "text/html; charset=utf-8");
		
		// Encode and wrap the MIME message into a gmail message
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		email.writeTo(buffer);
		byte[] rawMessageBytes = buffer.toByteArray();
		String encodedEmail = java.util.Base64.getUrlEncoder().encodeToString(rawMessageBytes);
		com.google.api.services.gmail.model.Message msg = new com.google.api.services.gmail.model.Message();
		msg.setRaw(encodedEmail);

		try {
			return service.users().messages().send("me", msg).execute().toString();
		} catch (GoogleJsonResponseException e) {
			// TODO(developer) - handle error appropriately
			GoogleJsonError error = e.getDetails();
			if (error.getCode() == 403) {
				System.err.println("Unable to create draft: " + e.getDetails());
			} else {
				throw e;
			}
		}
		return "";
	}

}