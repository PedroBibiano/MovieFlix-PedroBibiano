package pedro.bibiano.movieflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import pedro.bibiano.movieflix.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

  Optional<UserDetails> findUserByEmail(String email);
}
