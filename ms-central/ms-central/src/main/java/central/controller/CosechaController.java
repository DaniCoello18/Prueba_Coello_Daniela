package central.controller;

import central.model.Cosecha;
import central.service.CosechaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cosechas")
public class CosechaController {

    @Autowired
    private CosechaService cosechaService;

    @GetMapping
    public List<Cosecha> getAll() {
        return cosechaService.findAll();
    }

    @PostMapping
    public Cosecha create(@RequestBody Cosecha cosecha) {
        return cosechaService.save(cosecha);
    }
}