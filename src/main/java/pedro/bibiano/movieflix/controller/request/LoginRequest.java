package pedro.bibiano.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginRequest(@Schema(type = "String", description = "Email do Usuario")
                           String email,
                           @Schema(type = "String", description = "Senha do Usuario")
                           String password) {
}
