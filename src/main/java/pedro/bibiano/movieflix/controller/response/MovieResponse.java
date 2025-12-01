package pedro.bibiano.movieflix.controller.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record MovieResponse(@Schema(type = "Long", description = "id do filme")
                            Long id,
                            @Schema(type = "String", description = "Nome do filme")
                            String title,
                            @Schema(type = "String", description = "Descrição resumida do filme")
                            String description,

                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                            @Schema(type = "Date", description = "Data de lancamento do filme ex: 19/10/1999")
                            LocalDate releaseDate,
                            @Schema(type = "Double", description = "Score do filme ex: 9.9")
                            double rating,
                            @Schema(type = "array", description = "Lista de codigos de categorias do filme ")
                            List<CategoryResponse> catergories,
                            @Schema(type = "array", description = "Lista de cogigos de serviço de straming")
                            List<StreamingResponse> streamings) {
}
