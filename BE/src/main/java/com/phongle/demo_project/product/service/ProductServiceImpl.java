package com.phongle.demo_project.product.service;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.exception.AppException;
import com.phongle.demo_project.category.entity.Category;
import com.phongle.demo_project.category.repository.CategoryRepository;
import com.phongle.demo_project.product.dto.ProductActiveUpdateDto;
import com.phongle.demo_project.product.dto.ProductRequestDto;
import com.phongle.demo_project.product.dto.ProductResponseDto;
import com.phongle.demo_project.product.entity.Product;
import com.phongle.demo_project.product.mapper.ProductMapper;
import com.phongle.demo_project.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<ProductResponseDto> findAll() {
        List<Product> products = productRepository.findAll();
        return productMapper.toProductResponseDtoList(products);
    }

    @Override
    public ProductResponseDto findById(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        return productMapper.toProductResponseDto(product);
    }

    void validateProductForCreate(ProductRequestDto dto) {
        if(dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_NAME_IS_REQUIRED);
        }

        if(dto.getPrice() == null) {
            throw new AppException(ErrorCode.PRODUCT_PRICE_IS_REQUIRED);
        }

        if(dto.getCategoryIds() == null || dto.getCategoryIds().isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_CATEGORY_IS_REQUIRED);
        }

        if(dto.getImageUrl() == null || dto.getImageUrl().trim().isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_IMAGE_URL_IS_REQUIRED);
        }

        if(dto.getDescription() == null || dto.getDescription().isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_DESCRIPTION_IS_REQUIRED);
        }
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        validateProductForCreate(productRequestDto);

        List<Category> categories = categoryRepository.findAllById(productRequestDto.getCategoryIds());
        Product product = productMapper.toProduct(productRequestDto, categories);

        product.setIsActive(true);

        productRepository.save(product);

        return productMapper.toProductResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Integer id, ProductRequestDto productRequestDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        productMapper.updateProductFromDto(product, productRequestDto, categoryRepository.findAllById(productRequestDto.getCategoryIds()));

        productRepository.save(product);

        return productMapper.toProductResponseDto(product);
    }

    @Override
    public ProductResponseDto updateActiveStatus(Integer id, ProductActiveUpdateDto productActiveUpdateDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        product.setIsActive(productActiveUpdateDto.getIsActive());

//        productMapper.updateActiveStatus(product, productActiveUpdateDto);

        productRepository.save(product);

        return productMapper.toProductResponseDto(product);
    }

    @Override
    public void deleteProduct(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        productRepository.delete(product);
    }
}
