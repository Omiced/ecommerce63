package org.generation.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.generation.ecommerce.dto.DirectionsRequest;
import org.generation.ecommerce.dto.RegisterRequest;
import org.generation.ecommerce.model.Directions;
import org.generation.ecommerce.model.Users;
import org.generation.ecommerce.repository.DirectionsRepository;
import org.generation.ecommerce.repository.UsersRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsersService implements UserDetailsService {
    //Inyeccion de dependencias, utilizando lombok para evitar escribir el constructor
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final DirectionsRepository directionsRepository;


    public List<Users> getAllUsers(){
        return usersRepository.findAll();
    }

    public Users getUserById(Long id){
        return usersRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("El usuario con el id " + id + " no existe")
        );
    }

//    public Users addUser(Users user){
//        //1. obtenemos y codificamos el password antes de ser guardado en  la bd
//        String passwordEncripted = passwordEncoder.encode(user.getPassword());
//        //2. fijamos el password encriptado en el objeto usuario
//        user.setPassword(passwordEncripted);
//        return this.usersRepository.save(user);
//     }

    // Modificamos addUser para usar el DTO
    public Users addUser(RegisterRequest request){
        Users user = new Users();
        user.setName(request.name());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        // Faltaría setear roles si los tuvieras

        return usersRepository.save(user);
    }

     public Users updateUserById(Long id, Users updatedUser){
        Optional<Users> optionalUser = usersRepository.findById(id);
        if (optionalUser.isEmpty()) throw new IllegalArgumentException("El usuario con el id " + id + " no existe");
        Users originalUser =  optionalUser.get();

        //validaciones para saber si viene un dato a actualizar
         if(updatedUser.getName() != null) originalUser.setName(updatedUser.getName());
         if(updatedUser.getLastName() != null) originalUser.setLastName(updatedUser.getLastName());
         if(updatedUser.getEmail() != null) originalUser.setEmail(updatedUser.getEmail());
         if(updatedUser.getPassword() != null) originalUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
         return usersRepository.save(originalUser);
     }

     public Users deleteUserById(Long id){
         Optional<Users> optionalUser = usersRepository.findById(id);
         if (optionalUser.isEmpty()) throw new IllegalArgumentException("El usuario con el id " + id + " no existe");
         usersRepository.deleteById(id);
         return optionalUser.get();
     }

     public boolean validetUser(Users user){
         Optional<Users> optionalUser = usersRepository.findByEmail(user.getEmail());
         if(optionalUser.isEmpty()) throw new IllegalArgumentException("Los datos ingresados no son correctos");
         return passwordEncoder.matches(user.getPassword(), optionalUser.get().getPassword());
     }

    public Users addDirectionUser(Long idUser, DirectionsRequest direction){
        //1. primero verificar si existe el usuario y obtenerlo.
        Users user = usersRepository.findById(idUser).orElseThrow(
                () -> new IllegalArgumentException("El usuario con el id " + idUser + " no existe")
        );
        //2. crear un objeto basado en el modelo de directions
        Directions directionObject = new Directions();
        //3. verificar que informacion trae el dto directionRequest y asignarla al objto directions
        if(direction.getStreet() != null) directionObject.setStreet(direction.getStreet());
        if(direction.getSuburb() != null) directionObject.setSuburb(direction.getSuburb());
        if(direction.getZipCode() != null) directionObject.setZipCode(direction.getZipCode());
        if(direction.getCountry() != null) directionObject.setCountry(direction.getCountry());
        //4. fijar el usuario asociado a esa direccion en la direccion
        directionObject.setUser(user);
        //5. guardar la direccion en la bd
        directionsRepository.save(directionObject);
        // 6. guardar la direccion en la lista de direcciones del usuario
        user.getDirections().add(directionObject);
        // actualizar al usuario con su nueva lista de direcciones
        return usersRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usersRepository.findByEmail(email).orElseThrow(
                () -> new UsernameNotFoundException("Usuario no encontrado")
        );
    }
}
