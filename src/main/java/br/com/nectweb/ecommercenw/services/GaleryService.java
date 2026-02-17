package br.com.nectweb.ecommercenw.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.com.nectweb.ecommercenw.DTOS.GalleryDTO;
import br.com.nectweb.ecommercenw.entities.Gallery;
import br.com.nectweb.ecommercenw.entities.GalleryCarousel;
import br.com.nectweb.ecommercenw.entities.GalleryProducts;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.exceptions.TokenExpiredExceptions;
import br.com.nectweb.ecommercenw.repositories.GalleryRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.GaleryInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class GaleryService {

	@Value("${upload.dir}")
	private String uploadDir;

	@Autowired
	private GalleryRepository repository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private GaleryInterface galeryInterface;

	public List<Gallery> findAll() {
		return repository.findAll();
	}

	public List<GalleryCarousel> findAllGalleryCarousel() {
		return repository.findAllGalleryCarousel();
	}

	public Gallery findById(UUID id) {
		Optional<Gallery> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Imagem não encontrado"));
	}

	public Gallery insertGalleryProducts(MultipartFile file, String token, UUID idProd) {
		if (token != null && token.startsWith("Bearer ")) {
			if (file.isEmpty()) {
				throw new DBExceptions("Selecione um arquivo para upload");
			}

			String contentType = file.getContentType();
			if (!galeryInterface.isValidImageType(contentType)) {
				throw new DBExceptions("Formato de arquivo inválido");
			}

			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userUpload = (User) userRepository.findByEmail(user);

				if (userUpload.getUserRole() == UserRole.SELLER || userUpload.getUserRole() == UserRole.ADMIN) {
					byte[] bytes = file.getBytes();

					String originalFilename = file.getOriginalFilename();
					String newFileName = Instant.now().getEpochSecond() + "-"
							+ (originalFilename != null ? originalFilename.replaceAll(" ", "-").toLowerCase()
									: "default-file-name");

					java.nio.file.Path path = Paths.get(uploadDir + newFileName);

					File directory = new File(uploadDir);
					if (!directory.exists()) {
						directory.mkdir();
					}

					Files.write(path, bytes);

					GalleryProducts entity = new GalleryProducts(null, newFileName, null, userUpload);

					Product prod = productRepository.getReferenceById(idProd);

					prod.getGaleryProducts().add(entity);

					entity = repository.save(entity);

					return entity;
				}

			} catch (IOException e) {
				throw new DBExceptions("Erro ao carregar o arquivo");
			}
		}

		throw new TokenExpiredExceptions("Token inválido ou não existe");
	}

	public Gallery insertGalleryCarousel(MultipartFile file, String token, String altDesc, String linkProduct,
			Double priceProdcut, String msg) {
		if (token != null && token.startsWith("Bearer ")) {
			if (file.isEmpty()) {
				throw new DBExceptions("Selecione um arquivo para upload");
			}

			String contentType = file.getContentType();
			if (!galeryInterface.isValidImageType(contentType)) {
				throw new DBExceptions("Formato de arquivo inválido");
			}

			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userUpload = (User) userRepository.findByEmail(user);

				if (userUpload.getUserRole() == UserRole.SELLER || userUpload.getUserRole() == UserRole.ADMIN) {
					byte[] bytes = file.getBytes();

					String originalFilename = file.getOriginalFilename();
					String newFileName = Instant.now().getEpochSecond() + "-"
							+ (originalFilename != null ? originalFilename.replaceAll(" ", "-").toLowerCase()
									: "default-file-name");

					java.nio.file.Path path = Paths.get(uploadDir + newFileName);

					File directory = new File(uploadDir);
					if (!directory.exists()) {
						directory.mkdir();
					}

					Files.write(path, bytes);

					GalleryCarousel entity = new GalleryCarousel(null, newFileName, altDesc, userUpload);
					
					if(linkProduct != null) {
						entity.setLinkProduct(linkProduct);
					}
					
					if(priceProdcut != null) {
						entity.setPriceProdcut(priceProdcut);
					}
					
					if(msg != null) {
						entity.setMsg(msg);
					}


					entity = repository.save(entity);

					return entity;
				}

			} catch (IOException e) {
				throw new DBExceptions("Erro ao carregar o arquivo");
			}
		}

		throw new TokenExpiredExceptions("Token inválido ou não existe");
	}

	public GalleryDTO deleteImage(UUID id, String token) {
		Gallery obj = repository.findById(id)
				.orElseThrow(() -> new DBExceptions("Arquivo excluido ou não encontrado!"));

		token = token.substring(7);
		String user = userUtilsInterface.findByToken(token);
		User userUpload = (User) userRepository.findByEmail(user);

		if (userUpload.getId() != obj.getUserUpload().getId() && !userUpload.getUserRole().equals(UserRole.ADMIN))
			throw new DBExceptions("Você não tem permissão para excluir esta imagem!");

		File file = new File(uploadDir + "/" + obj.getName());
		if (file.exists()) {
			file.delete();
			repository.deleteById(obj.getId());
			GalleryDTO uploadsDTO = galeryInterface.converteDTO(obj.getId(), obj.getName());
			return uploadsDTO;
		}
		repository.deleteById(obj.getId());
		GalleryDTO uploadsDTO = galeryInterface.converteDTO(obj.getId(), obj.getName());
		return uploadsDTO;
	}

	public Page<GalleryDTO> findAllImageUser(String token, Integer page, Integer size, Direction sortDirection) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userUpload = (User) userRepository.findByEmail(user);
			List<Gallery> images = repository.findAll();

			List<GalleryDTO> responseImages = new ArrayList<>();

			for (Gallery x : images) {
				if (x.getUserUpload().getId().equals(userUpload.getId())) {
					responseImages.add(new GalleryDTO(x.getId(), x.getName()));
				}
			}

			PageRequest pageRequest = PageRequest.of(page, size, sortDirection, "name");

			int start = (int) pageRequest.getOffset();
			int end = Math.min((start + pageRequest.getPageSize()), responseImages.size());

			if (start > responseImages.size()) {
				return new PageImpl<>(new ArrayList<>(), pageRequest, responseImages.size());
			}
			return new PageImpl<>(responseImages.subList(start, end), pageRequest, responseImages.size());
		}

		throw new TokenExpiredExceptions("Token inválido!");
	}

	public MediaType getContentType(String fileName) {
		Path filePath = Paths.get(uploadDir).resolve(fileName);
		try {
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists() || resource.isReadable()) {
				String contentType = Files.probeContentType(filePath);
				MediaType mediaType = MediaType
						.parseMediaType(contentType != null ? contentType : "application/octet-stream");
				return mediaType;
			}
			throw new ResourceNotFoundException("Erro, imagem não processada!");

		} catch (IOException e) {
			throw new ResourceNotFoundException("Erro, imagem não processada!");
		}

	}

	public Resource getResource(String fileName) {
		Path filePath = Paths.get(uploadDir).resolve(fileName);
		try {
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists() || resource.isReadable()) {
				return resource;
			}
			return null;

		} catch (IOException e) {
			throw new ResourceNotFoundException("Erro, imagem não processada!");
		}

	}

}
