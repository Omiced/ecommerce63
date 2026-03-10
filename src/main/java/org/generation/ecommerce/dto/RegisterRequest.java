package org.generation.ecommerce.dto;

public record RegisterRequest
        (String name, String lastName,
         String password, String email) {
}
