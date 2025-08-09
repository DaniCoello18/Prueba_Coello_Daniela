package central.service;

import central.model.Cosecha;
import central.rabbitmq.MensajeProducer;
import central.repository.CosechaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CosechaService {

    @Autowired
    private CosechaRepository cosechaRepository;

    @Autowired
    private MensajeProducer mensajeProducer;

    public List<Cosecha> findAll() {
        return cosechaRepository.findAll();
    }

    public Cosecha save(Cosecha cosecha) {
        Cosecha savedCosecha = cosechaRepository.save(cosecha);
        // Publicar evento de nueva cosecha
        String message = "Nueva cosecha: " + savedCosecha.getTipo() + " (" + savedCosecha.getCantidad() + " kg)";
        mensajeProducer.sendNuevaCosechaMessage(message);
        return savedCosecha;
    }
}