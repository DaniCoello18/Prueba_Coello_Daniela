package central.controller;

import central.model.Mensaje;
import central.service.MensajeService;
import central.rabbitmq.MensajeProducer;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensajes")
public class MensajeController {

    private final MensajeService servicio;
    private final MensajeProducer producer;

    public MensajeController(MensajeService servicio, MensajeProducer producer) {
        this.servicio = servicio;
        this.producer = producer;
    }

    @PostMapping
    public Mensaje guardar(@RequestBody Mensaje mensaje) {
        producer.enviarMensaje(mensaje.getContenido());
        return servicio.guardar(mensaje);
    }

    @GetMapping
    public List<Mensaje> listar() {
        return servicio.listar();
    }
}
