package org.generation.ecommerce.service;

import org.generation.ecommerce.model.Products;
import org.generation.ecommerce.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {

    //aqui ocurre la inyección de dependencias
    private final ProductsRepository productsRepository;

    @Autowired // en versiones mas nuevas no es necesario ocupar esta anotacion para indicar
    // la inyeccion
    public ProductsService(ProductsRepository  productsRepository){
        this.productsRepository = productsRepository;
    }

    //obtener todos los productos
    public List<Products> getAllProducts(){
        return productsRepository.findAll();
    }

    //obtener un producto por id
    public Products getProductById(Long id){
        return productsRepository.findById(id).orElseThrow(
                //expresion lambda
                () -> new IllegalArgumentException("El producto con el id " + id + " no existe")
        );
    }

    //agregar un producto
    public Products addProduct(Products product){
        return productsRepository.save(product);
    }

    public Products  deleteProductById(Long id){
        //1. creando una variable temporal
        Products tmp = null;
        //2. early return , manejamos el caso en que no existe un producto con ese id
        if(!productsRepository.existsById(id)) throw new IllegalArgumentException("El producto con el id " + id + " no existe");
        //3. guardar el producto antes de ser borrado para poder retornarlo
        tmp = productsRepository.findById(id).get();
        //4. borrar el producto
        productsRepository.deleteById(id);
        //5. retornar el producto
        return tmp;
    }

    public Products updateProductById(Long id, Products productUpdates){
        //1. crando un Optional de tipo producto
        Optional<Products> optionalProduct = productsRepository.findById(id);
        //2. comprobando si existe el producto con ese id
        if(optionalProduct.isEmpty())throw new IllegalArgumentException("El producto con el id " + id + " no existe");
        //2. obtenemos el producto original (el que esta actualmente guardado en la bd)
        Products originalProduct = optionalProduct.get();
        //verificamos que informacion tiene el producto con las actualizaciones para solo actualizar las propiedades que tengan un valor
        if(productUpdates.getName() != null) originalProduct.setName(productUpdates.getName());
        if(productUpdates.getDescription() != null) originalProduct.setDescription(productUpdates.getDescription());
        if(productUpdates.getQuantity() != null) originalProduct.setQuantity(productUpdates.getQuantity());
        if(productUpdates.getPrice() != null) originalProduct.setPrice(productUpdates.getPrice());
        // el metodo save actualiza algo ya existente o crea algo nuevo
        return productsRepository.save(originalProduct);
    }


}
