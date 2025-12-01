package pedro.bibiano.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record CategoryResponse(@Schema(type =  "Long", description = "id da categoria")
                               Long id,
                               @Schema(type = "String", description = "nome da categoria ")
                               String name) {
}
