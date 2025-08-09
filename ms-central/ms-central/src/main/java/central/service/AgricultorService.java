package central.service;

import central.model.Agricultor;
import central.repository.AgricultorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgricultorService {
    @Autowired
    private AgricultorRepository agricultorRepository;

    public List<Agricultor> findAll() {
        return agricultorRepository.findAll();
    }

    public Optional<Agricultor> findById(Long id) {
        return agricultorRepository.findById(id);
    }

    public Agricultor save(Agricultor agricultor) {
        return agricultorRepository.save(agricultor);
    }

    public void deleteById(Long id) {
        agricultorRepository.deleteById(id);
    }
}