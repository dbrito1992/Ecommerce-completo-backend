package br.com.nectweb.ecommercenw.config;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import br.com.nectweb.ecommercenw.configsSecurity.services.BcryptPasswordService;
import br.com.nectweb.ecommercenw.entities.Address;
import br.com.nectweb.ecommercenw.entities.AddressOfStore;
import br.com.nectweb.ecommercenw.entities.AttributesProductsAvailables;
import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Comments;
import br.com.nectweb.ecommercenw.entities.Correios;
import br.com.nectweb.ecommercenw.entities.Coupon;
import br.com.nectweb.ecommercenw.entities.GalleryCarousel;
import br.com.nectweb.ecommercenw.entities.GalleryProducts;
import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.OrderItems;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.ProductFavorite;
import br.com.nectweb.ecommercenw.entities.Reviews;
import br.com.nectweb.ecommercenw.entities.ShippingTax;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.ShippingTaxEnum;
import br.com.nectweb.ecommercenw.repositories.AddressOfStoreRepository;
import br.com.nectweb.ecommercenw.repositories.AddressRepository;
import br.com.nectweb.ecommercenw.repositories.AttributesProductsAvailableRepository;
import br.com.nectweb.ecommercenw.repositories.CategoryRepository;
import br.com.nectweb.ecommercenw.repositories.CommentsRepository;
import br.com.nectweb.ecommercenw.repositories.CorreiosRepository;
import br.com.nectweb.ecommercenw.repositories.CouponRepository;
import br.com.nectweb.ecommercenw.repositories.GalleryRepository;
import br.com.nectweb.ecommercenw.repositories.InterestFreeInstallmentsRepository;
import br.com.nectweb.ecommercenw.repositories.OrderItemsRepository;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;
import br.com.nectweb.ecommercenw.repositories.ProductFavoriteRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.ReviewsRepository;
import br.com.nectweb.ecommercenw.repositories.ShippingRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.OrderInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.ProductInterface;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

	private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private GalleryRepository galleryRepository;

	@Autowired
	private ShippingRepository shippingRepository;

	@Autowired
	private BcryptPasswordService bcryptPasswordService;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ProductFavoriteRepository favoriteRepository;

	@Autowired
	private OrderItemsRepository orderItemsRepository;

	@Autowired
	private InterestFreeInstallmentsRepository freeInstallmentsRepository;

	@Autowired
	private AttributesProductsAvailableRepository attributesProductsAvailableRepository;

	@Autowired
	private CouponRepository couponRepository;

	@Autowired
	private CommentsRepository commentsRepository;

	@Autowired
	private ReviewsRepository reviewsRepository;

	@Autowired
	private AddressOfStoreRepository addressOfStoreRepository;

	@Autowired
	private CorreiosRepository correiosRepository;

	@Autowired
	private OrderInterface orderInterface;

	@Autowired
	private ProductInterface productInterface;

	@Override
	public void run(String... args) throws Exception {

		Correios co1 = new Correios(null, "0078952883", "49919097000120", "iaXZTPnUaqkCCBVRj3mXLjJfLTDdgB7HWtEFnX9L");

		correiosRepository.save(co1);

		AddressOfStore adrsStore = new AddressOfStore(null, "Rondon do Pará", "Jardelandia", "Rua José Rocha", "464",
				"Brasil", "6863800");

		addressOfStoreRepository.save(adrsStore);

		AttributesProductsAvailables attributesProductsAvailables = new AttributesProductsAvailables(null, "Tamanho");
		attributesProductsAvailables.setOptions(Arrays.asList("36", "37", "38", "39", "40", "41"));

		AttributesProductsAvailables attributesProductsAvailables2 = new AttributesProductsAvailables(null, "Cores");
		attributesProductsAvailables2.setOptions(Arrays.asList("Preto", "Branco", "Verde", "Vermelho", "Rosa", "Azul"));

		attributesProductsAvailableRepository
				.saveAll(Arrays.asList(attributesProductsAvailables, attributesProductsAvailables2));

		InterestFreeInstallments freeInstallments = new InterestFreeInstallments(null, 3L, 2);

		freeInstallmentsRepository.save(freeInstallments);

		Category cat1 = new Category(null, "Computadores");
		Category cat2 = new Category(null, "Vestuarios");
		Category cat3 = new Category(null, "Jardim");

		Category cat4 = new Category(null, "Chuteiras de campo");
		Category cat5 = new Category(null, "Adidas");
		Category cat6 = new Category(null, "Puma");
		Category cat7 = new Category(null, "Nike");
		
		Category cat8 = new Category(null, "Windows");
		Category cat9 = new Category(null, "Chave de ativação");

		cat5.setParentCategory(cat4);
		cat6.setParentCategory(cat4);
		cat7.setParentCategory(cat4);
		cat8.setParentCategory(cat1);
		cat9.setParentCategory(cat1);

		categoryRepository.saveAll(Arrays.asList(cat1, cat2, cat3, cat4, cat5, cat6, cat7, cat8, cat9));

		User u1 = new User(null, "1992diego1992@gmail.com", bcryptPasswordService.encondePass("1234567"),
				LocalDate.parse("21/06/1992", fmt), "09549443481", "Diego", "Brito", "84991223456", 1);
		User u2 = new User(null, "thais@test.com", bcryptPasswordService.encondePass("1234567"),
				LocalDate.parse("06/03/1996", fmt), "09549443484", "Thais", "Lima", "84991223457", 3);

		userRepository.saveAll(Arrays.asList(u1, u2));

		GalleryProducts glry1 = new GalleryProducts(null, "template_5.jpg", null, u1);
		GalleryProducts glry2 = new GalleryProducts(null, "template_1.jpg", null, u1);
		GalleryProducts glry3 = new GalleryProducts(null, "template_2.jpg", null, u1);
		GalleryProducts glry4 = new GalleryProducts(null, "template_3.jpg", null, u1);
		GalleryProducts glry5 = new GalleryProducts(null, "template_6.jpg", null, u2);
		GalleryProducts glry6 = new GalleryProducts(null, "template_8.jpg", null, u2);
		GalleryProducts glry7 = new GalleryProducts(null, "template_9.jpg", null, u2);
		GalleryProducts glry8 = new GalleryProducts(null, "template_10.jpg", null, u2);
		GalleryProducts glry9 = new GalleryProducts(null, "template_11.jpg", null, u2);

		GalleryCarousel glry10 = new GalleryCarousel(null, "template_10.jpg", "Descrição da imagem", null);
		GalleryCarousel glry11 = new GalleryCarousel(null, "template_11.jpg", "Descrição da imagem", null);

		galleryRepository
				.saveAll(Arrays.asList(glry1, glry2, glry3, glry4, glry5, glry6, glry7, glry8, glry9, glry10, glry11));

		Product prod1 = new Product(null, "Computador v1", "Descrição de computador", 1000.0, 0.0, 100L, u1, glry1, 3,
				productInterface.generateSku());
		Product prod2 = new Product(null, "Computador v2", "Descrição de computador 2", 1500.0, 2.0, 89L, u1, glry2, 3,
				productInterface.generateSku());
		Product prod3 = new Product(null, "Camisa Nova", "Descrição Camisa Nova", 100.0, 2.0, 90L, u2, glry3, 2,
				productInterface.generateSku());
		Product prod4 = new Product(null, "Vaso de Flores", "Descrição Vaso de Flores", 50.0, 3.0, 100L, u2, glry4, 1,
				productInterface.generateSku());

		prod1.setCategories(Arrays.asList(cat1, cat2, cat8, cat9));
		prod2.setCategories(Arrays.asList(cat1));
		prod3.setCategories(Arrays.asList(cat2));
		prod4.setCategories(Arrays.asList(cat3));

		prod1.setGaleryProducts(Arrays.asList(glry1, glry2));
		prod2.setGaleryProducts(Arrays.asList(glry3, glry4));
		prod3.setGaleryProducts(Arrays.asList(glry5, glry6));
		prod4.setGaleryProducts(Arrays.asList(glry7, glry8, glry9));

		prod1.setFreeInstallments(freeInstallments);
		prod2.setFreeInstallments(freeInstallments);
		prod3.setFreeInstallments(freeInstallments);
		prod4.setFreeInstallments(freeInstallments);

		productRepository.saveAll(Arrays.asList(prod1, prod2, prod3, prod4));

		Comments cmmts = new Comments(null, "Este produto é muito bom");
		cmmts.setProduct(prod1);
		cmmts.setUser(u1);

		commentsRepository.save(cmmts);

		Reviews r1 = new Reviews(null, 3);
		Reviews r2 = new Reviews(null, 4);
		Reviews r3 = new Reviews(null, 5);

		r1.setProduct(prod1);
		r2.setProduct(prod1);
		r3.setProduct(prod2);

		r1.setUser(u1);
		r2.setUser(u2);
		r3.setUser(u1);

		reviewsRepository.saveAll(Arrays.asList(r1, r2, r3));

		Address adrs1 = new Address(null, "Rondon do Pará", "Jardelandia", "Rua José Rocha", "464", "Brasil", "6863800",
				true, u2);

		Address adrs2 = new Address(null, "Rondon do Pará", "Jardelandia", "Rua José Rocha", "465", "Brasil", "6863800",
				true, u1);

		Address adrs3 = new Address(null, "Rondon do Pará", "Jardelandia", "Rua José Rocha", "466", "Brasil", "6863800",
				false, u1);

		addressRepository.saveAll(Arrays.asList(adrs1, adrs2, adrs3));

		Coupon cp1 = new Coupon(null, "CUPOM1", 2.0, LocalDate.parse("31/12/2024", fmt), 2L);
		Coupon cp2 = new Coupon(null, "CUPOM2", 4.0, LocalDate.parse("31/12/2024", fmt), 1L);
		Coupon cp3 = new Coupon(null, "CUPOM3", 1.0, LocalDate.parse("31/12/2024", fmt), 2L);

		cp1.setUsers(Arrays.asList(u1));
		cp2.setCategories(Arrays.asList(cat1, cat2));
		cp3.setProducts(Arrays.asList(prod1));

		u1.setCoupons(Arrays.asList(cp1));
		cat1.setCoupons(Arrays.asList(cp2));
		cat2.setCoupons(Arrays.asList(cp2));
		prod1.setCoupons(Arrays.asList(cp3));

		couponRepository.saveAll(Arrays.asList(cp1, cp2, cp3));
		productRepository.saveAll(Arrays.asList(prod1));
		userRepository.saveAll(Arrays.asList(u1));
		categoryRepository.saveAll(Arrays.asList(cat1, cat2));

		Order o1 = new Order(null, 4, u1, null);
		Order o2 = new Order(null, 4, u2, null);

		o1.setCoupon(cp1);

		orderRepository.saveAll(Arrays.asList(o1, o2));

		double tax1 = orderInterface.ShippingTaxValue(ShippingTaxEnum.valueOf(2));
		double tax2 = orderInterface.ShippingTaxValue(ShippingTaxEnum.valueOf(1));

		ShippingTax s2 = new ShippingTax(null, 2, o2, tax1);
		ShippingTax s1 = new ShippingTax(null, 1, o1, tax2);

		shippingRepository.saveAll(Arrays.asList(s1, s2));

		OrderItems oi1 = new OrderItems(null, 2, o1, prod1);
		OrderItems oi4 = new OrderItems(null, 2, o1, prod3);

		OrderItems oi2 = new OrderItems(null, 2, o2, prod1);
		OrderItems oi3 = new OrderItems(null, 2, o2, prod2);

		orderItemsRepository.saveAll(Arrays.asList(oi1, oi2, oi3, oi4));

		o1.setShippingTax(s1);
		o2.setShippingTax(s2);

		orderRepository.saveAll(Arrays.asList(o1, o2));

		ProductFavorite prodF = new ProductFavorite(null, u1, prod4);
		ProductFavorite prodF1 = new ProductFavorite(null, u1, prod3);
		ProductFavorite prodF2 = new ProductFavorite(null, u1, prod2);

		favoriteRepository.saveAll(Arrays.asList(prodF, prodF1, prodF2));
	}

}
