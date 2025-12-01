package pedro.bibiano.movieflix.controller.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest (@Schema(type = "String", description = "Nome do filme")
                            @NotEmpty(message = "titulo do filme é obrigatorio.")
                            String title,

                            @Schema(type = "String", description = "Descrição resumida do filme")
                            String description,

                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                            @Schema(type = "Date", description = "Data de lancamento do filme ex: 19/10/1999")
                            LocalDate releaseDate,
                            @Schema(type = "Double", description = "Score do filme ex: 9.9")
                            double rating,
                            @Schema(type = "array", description = "Lista de codigos de categorias do filme ")
                            List<Long> categories,
                            @Schema(type = "array", description = "Lista de cogigos de serviço de straming")
                            List<Long> streamings
                            ){
}
