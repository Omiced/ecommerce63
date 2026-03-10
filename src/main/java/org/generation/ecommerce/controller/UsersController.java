package org.generation.ecommerce.controller;


import lombok.AllArgsConstructor;
import org.generation.ecommerce.dto.DirectionsRequest;
import org.generation.ecommerce.model.Users;
import org.generation.ecommerce.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/users") //http://localhost:8080/api/users
@AllArgsConstructor
public class UsersController {
    private final UsersService usersService;
    @GetMapping// http://localhost:8080/api/users
    public List<Users> getAllUsers(){
        return usersService.getAllUsers();
    }

    @GetMapping(path="/{userId}") // http://localhost:8080/api/users/1
    public Users getUserById(@PathVariable("userId")Long id){
        return usersService.getUserById(id);
    }

//    @PostMapping
//    public Users addUser(@RequestBody Reg){
//        return usersService.addUser(user);
//    }

    @DeleteMapping(path = "/{userId}") // http://localhost:8080/api/users/1
    public Users deleteUserById(@PathVariable("userId")Long id){
        return usersService.deleteUserById(id);
    }

    @PutMapping(path = "/{userId}")
    public Users updateUserById(@PathVariable("userId")Long id,@RequestBody Users user){
        return usersService.updateUserById(id,user);
    }

    @PostMapping(path = "/{userId}/add-direction") //http://locahost:8080/api/users/id/add-direction
    public Users addDirectionUser(@PathVariable("userId") Long id, @RequestBody DirectionsRequest direction){
        return usersService.addDirectionUser(id, direction);
    }

//    @PostMapping(path = "/login")// PEticion tipo POST URL http://localhost:8080/api/users/login
//    public boolean loginUser(@RequestBody Users user){
//        return usersService.validetUser(user);
//    }
}
