package umg.edu.mantenimiento.controller;

import org.springframework.web.bind.annotation.*;
import umg.edu.mantenimiento.model.Tecnico;
import umg.edu.mantenimiento.service.TecnicoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tecnicos")
@CrossOrigin(origins = "*")
public class TecnicoController {

    private final TecnicoService service;

    public TecnicoController(TecnicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tecnico> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Optional<Tecnico> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Tecnico guardar(@RequestBody Tecnico tecnico) {
        return service.guardar(tecnico);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
