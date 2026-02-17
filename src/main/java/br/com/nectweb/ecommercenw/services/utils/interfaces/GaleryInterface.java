package br.com.nectweb.ecommercenw.services.utils.interfaces;

import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import br.com.nectweb.ecommercenw.DTOS.GalleryDTO;

public interface GaleryInterface {

	public GalleryDTO converteDTO(UUID id, String name);
	public String getFileExtension(MultipartFile file);
	public boolean isValidImageType(String contentType);
}
