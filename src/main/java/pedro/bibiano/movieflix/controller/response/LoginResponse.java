package pedro.bibiano.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponse(@Schema(type = "String", description = "token de validação")
                            String token) {
}
