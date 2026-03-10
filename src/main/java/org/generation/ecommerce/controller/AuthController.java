package org.generation.ecommerce.controller;


import lombok.RequiredArgsConstructor;
import org.generation.ecommerce.dto.AuthRequest;
import org.generation.ecommerce.dto.AuthResponse;
import org.generation.ecommerce.dto.RegisterRequest;
import org.generation.ecommerce.model.Users;
import org.generation.ecommerce.service.JwtService;
import org.generation.ecommerce.service.UsersService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth") //http://locahost:8080/api/auth ruta principal
@RequiredArgsConstructor
public class AuthController {
    private final UsersService usersService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register") // http://locahost:8080/api/auth/register
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request){
        //1. crear el usuario
        Users newUser = usersService.addUser(request);
        //2. generar el token
        String token = jwtService.generateToken(newUser);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")// http://locahost:8080/api/auth/login
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest){
        try {
            //1. usando el autheticationManager verificar las credencial del usuario
            authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(
                      authRequest.email(),
                      authRequest.password()
              )
            );

            //2. si todo bien, cargar la info al userdetails
            final UserDetails userDetails = usersService.loadUserByUsername(authRequest.email());

            final String jwtToken = jwtService.generateToken(userDetails);

            return ResponseEntity.ok(new AuthResponse(jwtToken));

        }catch (BadCredentialsException e){
            return ResponseEntity.status(401).body(new AuthResponse("Email o contraseña incorrectos"));
        }
    }

}
