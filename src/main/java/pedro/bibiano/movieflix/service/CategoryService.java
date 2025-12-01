package pedro.bibiano.movieflix.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pedro.bibiano.movieflix.entity.Category;
import pedro.bibiano.movieflix.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public List<Category> findAll(){
    return repository.findAll();
    }

    public Category saveCategory(Category category){
        return repository.save(category);
     }

     public Optional<Category> findById(Long id) {
        return repository.findById(id);
     }

     public void deleteByCategoryId (Long id){
        repository.deleteById(id);
     }
}
