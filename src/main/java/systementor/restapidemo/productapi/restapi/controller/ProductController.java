package systementor.restapidemo.productapi.restapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import systementor.restapidemo.productapi.restapi.model.CreateProductRequest;
import systementor.restapidemo.productapi.restapi.model.Product;
import systementor.restapidemo.productapi.restapi.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getProducts(){
        return productService.getAlProducts();
    }

    @GetMapping("/{id}")
    public Product getProducts(@PathVariable long id){
        return productService.getProductById(id);
    }



    @GetMapping("/")
    public Product getProductstest(@RequestParam long id){
        return productService.getProductById(id);
    }


    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequest request) {
        Product createProduct = productService.createProduct(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createProduct);
    }

}
