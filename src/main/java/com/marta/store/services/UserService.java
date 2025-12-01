package com.marta.store.services;

import com.marta.store.entities.Address;
import com.marta.store.entities.Category;
import com.marta.store.entities.Product;
import com.marta.store.entities.User;
import com.marta.store.repositories.*;
import com.marta.store.repositories.specifications.ProductSpec;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final EntityManager entityManager;
    private final CategoryRepository categoryRepository;
    private ProductRepository productRepository;

    @Transactional
    public void showEntityStates(){
        var user = User.builder()
                .name("Margo")
                .password("password")
                .email("email")
                .build();
        if (entityManager.contains(user))
            System.out.println("Persistant");
        else
            System.out.println("Transient/ Detached");

        userRepository.save(user);

        if (entityManager.contains(user))
            System.out.println("Persistant");
        else
            System.out.println("Transient/ Detached");
    }

    @Transactional
    public void showRelatedEntities(){
        var profile = profileRepository.findById(2L).orElseThrow();
        System.out.println(profile.getUser().getName());
    }

    public void fetchAddress(){
        var address = addressRepository.findById(2L).orElseThrow();
    }

    public void persistRelated(){
        var user = User.builder()
                .name("Miki")
                .password("123")
                .email("email")
                .build();
        var address = Address.builder()
                .street("street")
                .city("city")
                .zip("12345")
                .build();

        user.addAddress(address);
        userRepository.save(user);

    }
    public void deleteRelated(){
        var user = userRepository.findById(5L).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);
    }
    @Transactional
    public void manageProduct(){
//        var category = categoryRepository.findById(2L).orElseThrow();
//        var product = Product.builder()
//                .name("Product2")
//                .price(BigDecimal.valueOf(10))
//                .description("Description 2")
//                .category(category)
//                        .build();
//
//    productRepository.save(product);
//        var user = userRepository.findById(5L).orElseThrow();
//        var products = productRepository.findAll();
//        products.forEach(product -> {
//            user.addFavoriteProduct(product);
//            userRepository.save(user);
//        });
        productRepository.deleteById(1L);
    }
    @Transactional
    public void updateProductPrices(){
        productRepository.updateProductByCategory(BigDecimal.valueOf(20), 2L);
    }

    public void fetchProducts(){
        var product =  new Product();
        product.setName("Product");

        var macher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        var example = Example.of(product, macher);
        var products = productRepository.findAll(example);
        products.forEach(System.out::println);
    }

    public void findProductsByCriteria(){
        var products = productRepository.findProductByCriteria(null, BigDecimal.valueOf(1), null);
        products.forEach(System.out::println);
    }

    public void fetchProductsBySpecification(String name, BigDecimal minPrice,  BigDecimal maxPrice){
        Specification<Product> spec = (root, query, cb) -> null;
        if (minPrice != null) {
            spec = spec.and(ProductSpec.hasName("name"));
        }
        if (minPrice != null) {
            spec = spec.and(ProductSpec.hasPriceGraterThenOrEqualTo(minPrice));
        }
        if (maxPrice != null) {
            spec = spec.and(ProductSpec.hasPriceLessThenOrEqualTo(maxPrice));
        }
    productRepository.findAll(spec).forEach(System.out::println);

    }

    public void fetchSortedProducts(){
        var sort = Sort.by("name").and(
                Sort.by("price").descending()
        );
        productRepository.findAll(sort).forEach(System.out::println);
    }
    public void fetchPaginatedProducts(int pageNumber, int pageSize){
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Product> page =  productRepository.findAll(pageRequest);
        page.getContent().forEach(System.out::println);
        var totalPages = page.getTotalPages();
        var totalElements = page.getTotalElements();
        System.out.println("Total elements: " + totalElements);
        System.out.println("Total pages: " + totalPages);
    }

    @Transactional
    public void fetchUsers(){
        var users = userRepository.findAllWithAddresses();
        users.forEach(u -> {
            System.out.println(u);
            u.getAddresses().forEach(System.out::println);
        });
    }
    public void printLoyalProfiles(){
        var users = userRepository.findLoyalUsers(50);
        users.forEach (p -> System.out.println(p.getId() + " " + p.getEmail()));
    }
}
