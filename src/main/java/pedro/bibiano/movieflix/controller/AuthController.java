package pedro.bibiano.movieflix.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import pedro.bibiano.movieflix.controller.request.LoginRequest;
import pedro.bibiano.movieflix.controller.request.UserRequest;
import pedro.bibiano.movieflix.controller.response.LoginResponse;
import pedro.bibiano.movieflix.controller.response.MovieResponse;
import pedro.bibiano.movieflix.controller.response.UserResponse;


@Tag(name = "CategoryController", description = "Recurso responsavel pelo gerenciamento das categorias.")
public interface AuthController {

    @Operation(summary ="Registra um usuario", description = "Metodo Responsavel por realizar o registro de um usuario",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "usuario registrado com sucesso ",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = MovieResponse.class))))
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request);

    @Operation(summary ="loga um usuario", description = "Metodo Responsavel por realizar o login dos usuarios",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "usuario logado com sucesso",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = MovieResponse.class))))
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request);
}
