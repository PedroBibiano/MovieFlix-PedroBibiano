package pedro.bibiano.movieflix.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pedro.bibiano.movieflix.controller.request.LoginRequest;
import pedro.bibiano.movieflix.controller.request.UserRequest;
import pedro.bibiano.movieflix.controller.response.LoginResponse;
import pedro.bibiano.movieflix.controller.response.UserResponse;
import pedro.bibiano.movieflix.entity.User;
import pedro.bibiano.movieflix.exception.UsernameOrPasswordInvalidException;
import pedro.bibiano.movieflix.mapper.UserMapper;
import pedro.bibiano.movieflix.config.TokenService;
import pedro.bibiano.movieflix.service.UserService;

@RestController
@RequestMapping("/movieflix/auth")
@RequiredArgsConstructor
public class AuthControllerImpl {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
        User savedUser = userService.save(UserMapper.toUser(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(savedUser));

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(), request.password());
            Authentication authenticate = authenticationManager.authenticate(userAndPass);

            User user = (User) authenticate.getPrincipal();

            String token = tokenService.generateToken(user);

            return ResponseEntity.ok(new LoginResponse(token));

        } catch (BadCredentialsException e) {
            throw new UsernameOrPasswordInvalidException("usuario ou senha invalido.");
        }
    }
}
