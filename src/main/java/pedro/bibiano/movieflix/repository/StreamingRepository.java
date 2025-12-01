package pedro.bibiano.movieflix.repository;

import com.sun.jdi.LongValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pedro.bibiano.movieflix.entity.Streaming;

@Repository
public interface StreamingRepository extends JpaRepository<Streaming, Long> {

}
