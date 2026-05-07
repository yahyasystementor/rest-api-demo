package systementor.restapidemo.productapi.restapi.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import systementor.restapidemo.productapi.restapi.model.CreateProductRequest;
import systementor.restapidemo.productapi.restapi.model.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {



    private final Map<Long, Product> products = new LinkedHashMap<>();

    private long nextId = 1;


    public List<Product> getAlProducts(){
        return new ArrayList<>(products.values());
    }

    public Product getProductById(Long id) {
        Product product = products.get(id);

        if (product == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }
        return product;
    }


    public Product createProduct(CreateProductRequest request) {
        Product product = new Product(
                nextId++,
                request.name(),
                request.price(),
                request.category(),
                request.description()
        );
        products.put(product.id(),product);
        return product;
    }



}
