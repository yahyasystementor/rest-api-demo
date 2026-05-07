package systementor.restapidemo.productapi.restapi.model;

public record CreateProductRequest(

        String name,
        Double price,
        String category,
        String description
) {
}
