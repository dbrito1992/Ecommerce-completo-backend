package br.com.nectweb.ecommercenw.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import br.com.nectweb.ecommercenw.configsSecurity.services.BcryptPasswordService;
import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;
import br.com.nectweb.ecommercenw.entities.TaxDefaultStoreShipping;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.repositories.InterestFreeInstallmentsRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.TaxDefaultStoreShippingService;

@Configuration
@Profile("prod")
public class ProdConfig implements CommandLineRunner {
	
	private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	@Autowired
	private UserRepository repository;
	
	@Autowired
	private InterestFreeInstallmentsRepository freeInstallmentsRepository;
	
	@Autowired
	private BcryptPasswordService bcryptPasswordService;
	
	@Autowired
	private TaxDefaultStoreShippingService defaultStoreShippingService;
	
	@Value("${login.admin}")
	private String emailAdmin;
	
	@Value("${login.password}")
	private String passAdmin;

	@Override
	public void run(String... args) throws Exception {
		
		Locale.setDefault(Locale.US);
		
		InterestFreeInstallments freeInstallments = new InterestFreeInstallments(null, 3L, 2);
		
		TaxDefaultStoreShipping defaultStoreShipping = new TaxDefaultStoreShipping(null, new BigDecimal("5.0"));

		List<InterestFreeInstallments> objIFI = freeInstallmentsRepository.findAll();
		Optional<TaxDefaultStoreShipping> objTax = defaultStoreShippingService.findTax();
		
		if(objTax == null) defaultStoreShippingService.insertOrUpdate(defaultStoreShipping);
		
		if(objIFI.size() <= 0) freeInstallmentsRepository.save(freeInstallments);
		
		User userAdmin = new User(null, emailAdmin, bcryptPasswordService.encondePass(passAdmin),
				LocalDate.parse("21/06/1992", fmt), "12345678998", "Diego", "Brito", "84991223456", 1);
		User obj = (User) repository.findByEmail(userAdmin.getEmail());
		
		if(obj == null) repository.save(userAdmin);
		
	}

}
