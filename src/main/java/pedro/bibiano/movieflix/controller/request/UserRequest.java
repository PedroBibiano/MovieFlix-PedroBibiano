package pedro.bibiano.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record UserRequest(@Schema(type = "String", description = "Nome do Usuario")
                          String name,
                          @Schema(type = "String", description = "Email do Usuario")
                          String email,
                          @Schema(type = "String", description = "Senha do Usuario")
                          String password){
}
