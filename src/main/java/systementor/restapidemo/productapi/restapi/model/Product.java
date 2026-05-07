package systementor.restapidemo.productapi.restapi.model;

public record Product(
        Long id,
        String name,
        Double price,
        String category,
        String description
) {}
