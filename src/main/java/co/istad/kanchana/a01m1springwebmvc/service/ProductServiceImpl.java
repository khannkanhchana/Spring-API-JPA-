package co.istad.kanchana.a01m1springwebmvc.service;

import co.istad.kanchana.a01m1springwebmvc.domain.Category;
import co.istad.kanchana.a01m1springwebmvc.domain.Product;
import co.istad.kanchana.a01m1springwebmvc.dto.CreateProductRequest;
import co.istad.kanchana.a01m1springwebmvc.dto.ProductResponse;
import co.istad.kanchana.a01m1springwebmvc.repository.CategoryRepository;
import co.istad.kanchana.a01m1springwebmvc.repository.ProductRepository;
import co.istad.kanchana.a01m1springwebmvc.util.RandomUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


// make bean for used @Service
@Service
public class ProductServiceImpl implements ProductService{

    private final CategoryRepository categoryRepository;
    // inject product repository
    private final ProductRepository productRepository;


    public ProductServiceImpl(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }


    // get All Products
    @Override
    public Page<ProductResponse> getAll(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return productRepository.findAll(pageable)
                .map(product -> ProductResponse.builder()
                        .code(product.getCode())
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .picture(product.getPicture())
                        .isAvailable(product.getIsAvailable())
                        .build());
    }

    @Override
    public ProductResponse createNew(CreateProductRequest createProductRequest) {
        // to do
        // Validate(error) category ID
        Category category = categoryRepository
                .findById(createProductRequest.categoryId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND ,
                        "Category ID not found "));

        // Transfer data from DTO to Entity
        Product product = new Product();
        product.setName(createProductRequest.name());
        product.setDescription(createProductRequest.description());
        product.setPrice(createProductRequest.price());
        product.setPicture(createProductRequest.picture());
        product.setCategory(category);

        // Set generate data
        product.setCode(RandomUtil.generateProductCode());
        product.setIsAvailable(true);

        // Save data into database
        productRepository.save(product);
        return ProductResponse.builder()
                .code(product.getCode())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .picture(product.getPicture())
                .isAvailable(product.getIsAvailable())
                .build();
    }
}
