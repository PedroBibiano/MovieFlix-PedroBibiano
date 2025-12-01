package pedro.bibiano.movieflix.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pedro.bibiano.movieflix.controller.request.CategoryRequest;
import pedro.bibiano.movieflix.controller.response.CategoryResponse;
import pedro.bibiano.movieflix.entity.Category;
import pedro.bibiano.movieflix.mapper.CategoryMapper;
import pedro.bibiano.movieflix.service.CategoryService;

import java.util.List;

@RestController()
@RequestMapping("/movieflix/category")
@RequiredArgsConstructor
public class CategoryControllerImpl implements CategoryController{

    private final CategoryService categoryService;

    @GetMapping()
    public ResponseEntity<List<CategoryResponse>> getAllCategies(){
      List<CategoryResponse> categories = categoryService.findAll()
              .stream()
              .map(CategoryMapper::toCategoryResponse)
              .toList();

      return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> saveCategory(@Valid @RequestBody CategoryRequest request){
        Category newCategory = CategoryMapper.toCategory(request);
        Category savedCategory = categoryService.saveCategory(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryResponse(savedCategory));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getByCategoryId(@PathVariable Long id) {
        return categoryService.findById(id)
                .map(category -> ResponseEntity.ok(CategoryMapper.toCategoryResponse(category)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteByCategoryId(@PathVariable Long id){
        categoryService.deleteByCategoryId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
