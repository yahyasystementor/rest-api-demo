package systementor.restapidemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;
import systementor.restapidemo.fakestoreapi.model.Product;

import java.net.http.HttpClient;

@SpringBootApplication
public class RestApiDemoApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(RestApiDemoApplication.class, args);

    }


    @Override
    public void run(String... args) {
        String url = "https://fakestoreapi.com/products";

        RestTemplate restTemplate = new RestTemplate();

        Product[] products = restTemplate.getForObject(
                url,
                Product[].class
        );


        if (products == null) {
            System.out.println("No products found");
        }

        for(Product product: products) {
            System.out.println("----------------");
            System.out.println("ID: " + product.getId());
            System.out.println("Title: " + product.getTitle());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Description: " + product.getDescription());
            System.out.println("Rating" + product.getRating().getRate());
            System.out.println("Count" + product.getRating().getDount());
        }


    }



}
