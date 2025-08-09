package central.service;

import central.model.Mensaje;
import central.repository.MensajeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MensajeService {
    private final MensajeRepository repository;

    public MensajeService(MensajeRepository repository) {
        this.repository = repository;
    }

    public Mensaje guardar(Mensaje mensaje) {
        return repository.save(mensaje);
    }

    public List<Mensaje> listar() {
        return repository.findAll();
    }
}
