package pedro.bibiano.movieflix.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import pedro.bibiano.movieflix.controller.request.StreamingRequest;
import pedro.bibiano.movieflix.controller.response.MovieResponse;
import pedro.bibiano.movieflix.controller.response.StreamingResponse;

import java.util.List;
@Tag(name = "StreamingController", description = "Recurso responsavel pelo gerenciamento dos streamings.")
public interface StreamingController {

    @Operation(summary ="Retornar Streamings", description = "Metodo Responsavel por realizar o retorno de todos os **Streamings** cadastrados",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "Retorna todos os **streamings** cadastrados ",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = MovieResponse.class))))
    public ResponseEntity<List<StreamingResponse>> getAll();

    @Operation(summary ="Salvar **Streamings**", description = "Metodo Responsavel por realizar o salvamento de um novo **streaming**",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "201", description = "**Streaming** salvo com sucesso.",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    public ResponseEntity<StreamingResponse> save(@Valid @RequestBody StreamingRequest request);

    @Operation(summary ="Buscar **Streaming** por Id", description = "Metodo Responsavel por realizar a busca de um **streaming** por id ex: /{id}",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "**Streaming** do id: xx retornado com sucesso",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    @ApiResponse(responseCode = "404", description = "**Streaming** não encontrado", content = @Content())
    public ResponseEntity<StreamingResponse> getById(@PathVariable Long id);

    @Operation(summary ="Deleta **Streaming** por id", description = "Metodo Responsavel por deletar um **streaming**",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "204", description = "**Streaming** deletado com sucesso",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    @ApiResponse(responseCode = "404", description = "**Streaming** não encontrado", content = @Content())
    public ResponseEntity<Void> deleteByStreamingId(@PathVariable Long id);
}