package pedro.bibiano.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record UserResponse(@Schema(type = "Long", description = "Id do Usuario")
                           Long id,
                           @Schema(type = "String", description = "Nome do Usuario")
                           String name,
                           @Schema(type = "String", description = "Email do Usuario")
                           String email){


}
