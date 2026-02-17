package br.com.nectweb.ecommercenw.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.DiscountProductCategorieDTO;
import br.com.nectweb.ecommercenw.DTOS.ProductDTO;
import br.com.nectweb.ecommercenw.entities.AttributesOptionsProducts;
import br.com.nectweb.ecommercenw.entities.AttributesProduct;
import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.GalleryProducts;
import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.StatusProducts;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.AttributesOptionsProductsRepository;
import br.com.nectweb.ecommercenw.repositories.AttributesProductRepository;
import br.com.nectweb.ecommercenw.repositories.CategoryRepository;
import br.com.nectweb.ecommercenw.repositories.InterestFreeInstallmentsRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.ProductInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {

	@Value("${upload.dir}")
	private String uploadDir;

	@Autowired
	private ProductRepository repository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private AttributesProductRepository attributesProductRepository;

	@Autowired
	private AttributesOptionsProductsRepository attributesOptionsProductsRepository;

	@Autowired
	private InterestFreeInstallmentsRepository freeInstallmentsRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private ProductInterface productInterface;

	public Page<Product> findAll(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "name"));
		return repository.findAll(pageable);
	}

	public Product findById(UUID id) {
		Optional<Product> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
	}

	public Product findByUrlFrienly(String urlProductFrienly) {
		try {
			Product obj = repository.searchProductName(urlProductFrienly);
			return obj;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public Page<Product> searchProduct(String name, int page, int size, Direction sortDirection) {
		if (name == null)
			throw new ResourceNotFoundException("Campo vázio");
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "name"));
		return repository.searchProduct(name, pageable);
	}

	public Page<Product> listProductsSale(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "discount"));
		return repository.listProductsSale(pageable);
	}

	public Page<Product> listProductsSalePerCategory(UUID idCate, int page, int size, Direction sortDirection) {
		Category cate = categoryRepository.findById(idCate)
				.orElseThrow(() -> new DBExceptions("Categoria não existe."));

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "discount"));
		return repository.listProductsSalePerCategory(cate.getId(), pageable);
	}

	public Page<Product> bestSellers(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "mediaReviews"));

		List<Product> products = repository.findAll().stream()
				.sorted((r1, r2) -> Double.compare(r2.getMediaReviews(), r1.getMediaReviews()))
				.collect(Collectors.toList());

		int start = (int) pageable.getOffset();
		int end = Math.min((start + pageable.getPageSize()), products.size());

		List<Product> paginatedProducts = products.subList(start, end);

		return new PageImpl<>(paginatedProducts, pageable, products.size());
	}

	public Product insert(String token, Product obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			if (userPost.getUserRole() == UserRole.SELLER || userPost.getUserRole() == UserRole.ADMIN) {
				try {
					Product prod = new Product(null, obj.getName(), obj.getDescription(), obj.getPrice(),
							obj.getDiscount(), obj.getQuantity(), userPost, obj.getImagePrincipal(),
							obj.getStatus().getCode(), productInterface.generateSku());
					prod.setCategories(obj.getCategories());
					prod.setGaleryProducts(obj.getGaleryProducts());

					InterestFreeInstallments freeInstallments = freeInstallmentsRepository
							.findFirst(PageRequest.of(0, 1)).get(0);
					if (freeInstallments != null)
						prod.setFreeInstallments(freeInstallments);

					if (obj.getAttributesProducts() != null) {
						prod = repository.save(prod);
						for (AttributesProduct attributesProduct : obj.getAttributesProducts()) {
							attributesProduct.setProduct(prod);
							attributesProductRepository.save(attributesProduct);
							for (AttributesOptionsProducts x : attributesProduct.getOptions()) {
								x.setAttributesProduct(attributesProduct);
							}
							attributesOptionsProductsRepository.saveAll(attributesProduct.getOptions());

							attributesProduct.setOptions(attributesProduct.getOptions());
						}

						prod.setAttributesProducts(obj.getAttributesProducts());
					}

					prod = repository.save(prod);
					return prod;
				} catch (DataIntegrityViolationException e) {
					throw new DBExceptions("Categoria ou imagem não existe ou nome de produto já em uso!");
				} catch (Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
			throw new DBExceptions("Usuário inválido!");
		}
		throw new DBExceptions("Token inválido");
	}

	public Product Update(String token, Product obj, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Product prod;
			try {
				prod = repository.getReferenceById(id);
				if (userPost.getId().equals(prod.getSeller().getId()) || userPost.getUserRole() == UserRole.ADMIN) {
					productInterface.updateData(prod, obj);
					return repository.save(prod);

				}
				throw new DBExceptions("Usuário inválido!");
			} catch (DataIntegrityViolationException e) {
				throw new DBExceptions("Algum campo faltando!");
			} catch (EntityNotFoundException e) {
				throw new DBExceptions("Produto não existe!");
			}

		}
		throw new DBExceptions("Token inválido");
	}

	public List<Product> UpdateProductPerCategory(String token, DiscountProductCategorieDTO obj, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			List<Product> prods;
			try {
				prods = categoryRepository.updateProductsPerCategory(id);

				for (Product x : prods) {
					if (userPost.getId().equals(x.getSeller().getId()) || userPost.getUserRole() == UserRole.ADMIN) {
						productInterface.updateProductsPerCategpryData(x, obj);
						repository.save(x);

					}
				}

				return prods;

			} catch (DataIntegrityViolationException e) {
				throw new DBExceptions("Algum campo faltando!");
			} catch (EntityNotFoundException e) {
				throw new DBExceptions("Produto não existe!");
			}

		}
		throw new DBExceptions("Token inválido");
	}

	public ProductDTO delete(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Product prod;
			try {
				prod = repository.getReferenceById(id);
				prod.getCategories().clear();
				prod.getGaleryProducts().clear();
				if (userPost.getId() == prod.getSeller().getId() || userPost.getUserRole() == UserRole.ADMIN) {
					ProductDTO responseDto = productInterface.convertDeleteDto(prod);
					repository.delete(prod);
					return responseDto;
				}
				throw new DBExceptions("Usuário inválido!");
			} catch (DataIntegrityViolationException e) {
				throw new DBExceptions("ID categoria não existe!");
			} catch (EntityNotFoundException e) {
				throw new DBExceptions("ID produto não existe!");
			}

		}
		throw new DBExceptions("Token inválido");
	}

	public Product duplicated(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			Product prod;
			try {
				prod = repository.getReferenceById(id);
				if (userPost.getId() == prod.getSeller().getId() || userPost.getUserRole() == UserRole.ADMIN) {
					String newName = prod.getName() + " duplicated";

					Product prodDuplicated = new Product(null, newName, prod.getDescription(), prod.getPrice(),
							prod.getDiscount(), prod.getQuantity(), userPost, prod.getImagePrincipal(),
							StatusProducts.DRAFT.getCode(), productInterface.generateSku());

					prodDuplicated.setFreeInstallments(prod.getFreeInstallments());

					List<AttributesProduct> attributesProdDuplicated = new ArrayList<>();

					for (AttributesProduct x : prod.getAttributesProducts()) {
						AttributesProduct newAtt = new AttributesProduct(x.getId());
						attributesProdDuplicated.add(newAtt);
					}

					prodDuplicated.setAttributesProducts(attributesProdDuplicated);

					List<Category> categoryProdDuplicated = new ArrayList<>();

					for (Category x : prod.getCategories()) {
						Category newCategory = new Category(x.getId(), x.getName());
						categoryProdDuplicated.add(newCategory);
					}

					prodDuplicated.setCategories(categoryProdDuplicated);

					List<GalleryProducts> galleryProdDuplicated = new ArrayList<>();

					for (GalleryProducts x : prod.getGaleryProducts()) {
						GalleryProducts newGallery = new GalleryProducts(x.getId(), x.getName(), x.getAltDesc(),
								x.getUserUpload());
						galleryProdDuplicated.add(newGallery);
					}

					prodDuplicated.setGaleryProducts(galleryProdDuplicated);

					return repository.save(prodDuplicated);
				}
				throw new DBExceptions("Usuário inválido!");
			} catch (DataIntegrityViolationException e) {
				throw new DBExceptions("ID categoria não existe!");
			} catch (EntityNotFoundException e) {
				throw new DBExceptions("ID produto não existe!");
			}
		}
		throw new DBExceptions("Token inválido");
	}

}
