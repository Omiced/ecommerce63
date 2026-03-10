package org.generation.ecommerce.controller;


import org.generation.ecommerce.model.Products;
import org.generation.ecommerce.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//con esta anotacion indicamos que es un controlador tipo rest
@RestController
//con esta definimos la url principal de este controlador
@RequestMapping(path="/api/products") // http://localhost:8080/api/products endpoint principal de products
public class ProductsController {
    //inyeccion de dependencias por constructor
    private final ProductsService productsService;

    @Autowired
    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping // la url a la que se hace esta peticon es http://localhost:8080/api/products
    public List<Products> getAllProducts(){
        return productsService.getAllProducts();
    }

    @GetMapping(path = "/{productId}") // url para esta peticion http://localhost:8080/api/products/id
    public Products getProductById(@PathVariable("productId")Long id){
        return productsService.getProductById(id);
    }

    @PostMapping // url para la peticion http://localhost:8080/api/products, aqui vamos a enviar la peticion como POST
    public Products addProduct(@RequestBody Products product){
        return productsService.addProduct(product);
    }

    @DeleteMapping(path = "/{productId}") // Peticion tipo DELETE  URL http://localhost:8080/api/products/id
    public Products deleteProductById(@PathVariable("productId") Long id){
        return productsService.deleteProductById(id);
    }

    // Peticion tipo PUT, requiere el id y el objeto tipo product con las actualizaciones
    @PutMapping(path = "/{productId}") // Peticion tipo PUT  URL http://localhost:8080/api/products/id
    public Products updateProductById(@PathVariable("productId") Long id, @RequestBody Products product){
        return productsService.updateProductById(id, product);
    }




}
