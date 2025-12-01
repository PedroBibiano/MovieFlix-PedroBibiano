package pedro.bibiano.movieflix.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pedro.bibiano.movieflix.entity.Streaming;
import pedro.bibiano.movieflix.repository.StreamingRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {
    private final StreamingRepository repository;

    public List<Streaming> findAll(){
        return repository.findAll();
    }

    public Streaming save(Streaming streaming){
        return repository.save(streaming);
    }

    public Optional<Streaming> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {repository.deleteById(id);}
}
