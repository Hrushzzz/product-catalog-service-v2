package dev.hrushikesh.product_catalog_service_v2.services;

import dev.hrushikesh.product_catalog_service_v2.dtos.UserDTO;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import dev.hrushikesh.product_catalog_service_v2.models.State;
import dev.hrushikesh.product_catalog_service_v2.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service("storageProductService")
@Primary
public class StorageProductService implements IProductService{

    private ProductRepository productRepository;

    @Autowired
    private RestTemplate restTemplate;

    public StorageProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product getProductById(Long id) {
        Optional<Product> productOptional = productRepository.findById(id);
        return productOptional.orElse(null);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product createProduct(Product input) {
        Optional<Product> productOptional = productRepository.findById(input.getId());
        if (productOptional.isEmpty()) {
            return productRepository.save(input);
        } else {
            // we can throw an exception that product already exists
            return null;
        }
    }

    //PUT request
    //this will update the entire product
    @Override
    public Product updateProduct(Product input, Long productId) {
        Optional<Product> productOptional = productRepository.findById(productId);
        if (productOptional.isEmpty()) {
            return null;
        } else {
            input.setId(productId);
            input.setPrice(productOptional.get().getPrice());
            input.setName(productOptional.get().getName());
            input.setDescription(productOptional.get().getDescription());

            return productRepository.save(input);
        }
    }

    public boolean deleteProduct(Long productId) {
        Optional<Product> productOptional = productRepository.findById(productId);
        if (productOptional.isEmpty()) {
            return false;
        } else {
            Product product = productOptional.get();
            if(product.getState().equals(State.ACTIVE)) {
                product.setState(State.INACTIVE);
                productRepository.save(product);
                return true;
            }
        }
        return false;
    }

    @Override
    public Product getProductBasedOnUserScope(Long productId, Long userId) {

        Optional<Product> product = productRepository.findById(productId);

        /*
        check if product is listed or not
         */

        //If product is not listed, call into the user service

        try {
            UserDTO userDto = restTemplate.getForEntity(
                    "http://userauthservice/users/{userId}",
                    UserDTO.class,
                    userId).getBody();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        /*
        get list of IP addresses of user-auth-service-v2 from eureka server
        using client side load balancing to call the user-auth-service-v2
         */
        return null;
    }
}

/*
LAZY = not doing everything beforehand

whenever you try to fetch category, it will not fetch products beforehand
only when you try to access products, then it will fetch


EAGER = it will be fetched beforehand

Join is default choice of eager fetch.
2 select statements is better than join performed by JPA
actually tell jpa to not use join, instead set mode to select

Eager will always be eager doesn't really matter what mode it is
if the mode is join
if the mode is select => run 3 queries, it will run regardless

1. N+1 solutions

lazy  + select = N + 1 (batch size = 1)
1. get all categories
2. select * from products where category_id = ?  => N times


a. use lazy + sub select mode (2 queries)
b. use batch fetching(n(batch size) size in parent table)

if you specify batch size = n, we will see 1 + (N / n) queries

 */
