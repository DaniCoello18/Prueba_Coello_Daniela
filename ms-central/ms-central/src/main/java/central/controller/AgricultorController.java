package central.controller;

import central.model.Agricultor;
import central.service.AgricultorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agricultores")
public class AgricultorController {
    @Autowired
    private AgricultorService agricultorService;

    @GetMapping
    public List<Agricultor> getAll() {
        return agricultorService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agricultor> getById(@PathVariable Long id) {
        return agricultorService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Agricultor> create(@Valid @RequestBody Agricultor agricultor) {
        return ResponseEntity.ok(agricultorService.save(agricultor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agricultor> update(@PathVariable Long id, @Valid @RequestBody Agricultor agricultor) {
        return agricultorService.findById(id)
                .map(existing -> {
                    agricultor.setId(id);
                    return ResponseEntity.ok(agricultorService.save(agricultor));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (agricultorService.findById(id).isPresent()) {
            agricultorService.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}