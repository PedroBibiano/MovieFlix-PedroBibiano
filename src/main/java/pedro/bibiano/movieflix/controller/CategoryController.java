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
import pedro.bibiano.movieflix.controller.request.CategoryRequest;
import pedro.bibiano.movieflix.controller.response.CategoryResponse;
import pedro.bibiano.movieflix.controller.response.MovieResponse;

import java.util.List;

@Tag(name = "CategoryController", description = "Recurso responsavel pelo gerenciamento das categorias.")
public interface CategoryController {

    @Operation(summary ="Retornar Categorias", description = "Metodo Responsavel por realizar o retorno de todas as Categorias cadastradas",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "Retorna todos as categorias cadastradas ",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = MovieResponse.class))))
    public ResponseEntity<List<CategoryResponse>> getAllCategies();

    @Operation(summary ="Salvar Categorias", description = "Metodo Responsavel por realizar o salvamento de um nova categoria",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "201", description = "Categoria salva com sucesso.",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    public ResponseEntity<CategoryResponse> saveCategory(@Valid @RequestBody CategoryRequest request);

    @Operation(summary ="Buscar Categoria por Id", description = "Metodo Responsavel por realizar a busca de uma categoria por id ex: /{id}",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "200", description = "Categoria do id: xx retornado com sucesso",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    @ApiResponse(responseCode = "404", description = "Categoria não encontrada", content = @Content())
    public ResponseEntity<CategoryResponse> getByCategoryId(@PathVariable Long id);

    @Operation(summary ="Deleta Categoria por id", description = "Metodo Responsavel por deletar uma cateogoria",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponse(responseCode = "204", description = "Categoria deletada com sucesso",
            content = @Content(schema = @Schema(implementation = MovieResponse.class)))
    @ApiResponse(responseCode = "404", description = "Categoria não encontrado", content = @Content())
    public ResponseEntity<Void> deleteByCategoryId(@PathVariable Long id);
}
