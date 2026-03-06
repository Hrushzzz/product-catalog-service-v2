package dev.hrushikesh.product_catalog_service_v2.services;

import dev.hrushikesh.product_catalog_service_v2.clients.FakeStoreAPIClient;
import dev.hrushikesh.product_catalog_service_v2.dtos.FakestoreProductDTO;
import dev.hrushikesh.product_catalog_service_v2.models.Category;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


/*
Rest template is a library we are using to talk to 3rd party APIs
 */
@Service
public class FakestoreProductService implements IProductService {

    private FakeStoreAPIClient fakeStoreAPIClient;

    public FakestoreProductService(FakeStoreAPIClient fakeStoreAPIClient) {
        this.fakeStoreAPIClient = fakeStoreAPIClient;
    }

    @Override
    public Product getProductById(Long id) {
        ResponseEntity<FakestoreProductDTO> fakestoreProductDTOResponseEntity = fakeStoreAPIClient.getForEntity(
                "https://fakestoreapi.com/products/{id}",
                FakestoreProductDTO.class,
                id
        );

        if (fakeStoreAPIClient.validateResponse(fakestoreProductDTOResponseEntity)) {
            return fakestoreProductDTOResponseEntity.getBody().convertToProduct(fakestoreProductDTOResponseEntity.getBody());
        }
        return null;

        /*
        NOTE :: To convert x to y, write that code in x

        FakeStoreProductDTO to Product
        A to B

        a.convert(a) -> b

        B{
            convert(){}
        }
         */
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        ResponseEntity<FakestoreProductDTO[]> response = fakeStoreAPIClient.getForEntity(
                "https://fakestoreapi.com/products",
                FakestoreProductDTO[].class);

        if (fakeStoreAPIClient.validateResponse(response)) {
            FakestoreProductDTO[] fakestoreProductDTOs = response.getBody();

            for (FakestoreProductDTO fakestoreProductDTO : fakestoreProductDTOs) {
                products.add(fakestoreProductDTO.convertToProduct(fakestoreProductDTO));
            }
            return products;
        }
        return null;

        /*
        List class
        common functionalities
        add, remove, update, size, find, etc
        List<T> => List<T>
         */
    }

    @Override
    public Product createProduct(Product inputProduct) {
        Product product = new Product();
        ResponseEntity<FakestoreProductDTO> fakestoreProductDTOResponseEntity = fakeStoreAPIClient.postForEntity(
                "https://fakestoreapi.com/products",
                inputProduct,
                FakestoreProductDTO.class
        );
        if (!fakestoreProductDTOResponseEntity.getStatusCode().is2xxSuccessful() || fakestoreProductDTOResponseEntity.getBody() == null) {
            throw new RuntimeException("Failed to create product in FakeStore");
        }
        FakestoreProductDTO fakestoreProductDTO = fakestoreProductDTOResponseEntity.getBody();
        product.setId(fakestoreProductDTO.getId());
        product.setName(fakestoreProductDTO.getTitle());
        product.setDescription(fakestoreProductDTO.getDescription());
        product.setPrice(fakestoreProductDTO.getPrice());
        product.setImageUrl(fakestoreProductDTO.getImage());
        if (fakestoreProductDTO.getCategory() != null) {
            Category category = new Category();
            category.setName(fakestoreProductDTO.getCategory());
            product.setCategory(category);
        }
        return product;
    }

    @Override
    public Product updateProduct(Product product, Long productId) {
        FakestoreProductDTO fakestoreProductDto = product.convertToFakeStoreProduct();
        ResponseEntity<FakestoreProductDTO> fakestoreProductDTOResponseEntity = fakeStoreAPIClient.putForEntity(
                "https://fakestoreapi.com/products/{id}",
                fakestoreProductDto,
                FakestoreProductDTO.class,
                productId
        );

        if (fakeStoreAPIClient.validateResponse(fakestoreProductDTOResponseEntity)) {
            return product;
        }
        return null;
    }

    @Override
    public Product getProductBasedOnUserScope(Long productId, Long userId) {
        return null;
    }
}


 /*
    Generics?
    <T>
    Type erasure
    1. Compiling(Writing code)
    2. Runtime(Running code)

    List<String>
    List<Integer>

    Java checks your code to make sure you are not putting
    an integer into a string list. very strict.

    However, as soon as you compile the code, java "erases" the specific type inside the brackets.

    List<T> ls = new List<>();

    List => class

    List<Integer> just becomes a list for Java
    List<String> just becomes a list for Java

    Rest template needs to know exactly what class to create.
    Solution - Use arrays as they don't suffer from type erasure.

    Why do we have type erasure? - concept of generics.

    PUT - replaces/updates the entire product
    PATCH - partially updates the product
     */
