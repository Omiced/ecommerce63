package org.generation.ecommerce.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DirectionsRequest {
    //dto data transfer object -> pojo
    private String street;
    private String suburb;
    private String zipCode;
    private String country;
}
