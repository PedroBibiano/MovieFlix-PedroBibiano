package pedro.bibiano.movieflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pedro.bibiano.movieflix.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository <Category, Long> {

}
