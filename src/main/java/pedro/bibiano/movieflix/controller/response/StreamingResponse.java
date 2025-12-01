package pedro.bibiano.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record StreamingResponse(@Schema(type = "Long", description = "id do Streaming")
                                Long id,
                                @Schema(type = "String", description = "Nome do Streaming")
                                String name) {
}
