package br.com.nectweb.ecommercenw.services.utils.interfaces;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.com.nectweb.ecommercenw.DTOS.GalleryDTO;

@Service
public class GaleryUtils implements GaleryInterface {

	@Override
	public GalleryDTO converteDTO(UUID id, String name) {
		GalleryDTO galleryDTO = new GalleryDTO(id, name);
		return galleryDTO;	
	}

	@Override
	public boolean isValidImageType(String contentType) {
		return contentType.equals("image/jpeg") || contentType.equals("image/png") || contentType.equals("image/gif")
				|| contentType.equals("image/svg+xml");
	}

	@Override
	public String getFileExtension(MultipartFile file) {
		String originalFilename = file.getOriginalFilename();

		if (originalFilename != null && originalFilename.contains(".")) {
			return originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
		}
		return "";
	}
}
