package pedro.bibiano.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

public record CategoryRequest (
        @Schema(type = "String", description = "Nome da Categoria")
        @NotEmpty(message = "nome da categoria é obrigatorio")
        String name){
}
