package pedro.bibiano.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder
public record StreamingRequest(
        @Schema(type = "String", description = "Nome do Straming")
        @NotEmpty(message = "nome do streaming é obrigatorio")
        String name) {
}
