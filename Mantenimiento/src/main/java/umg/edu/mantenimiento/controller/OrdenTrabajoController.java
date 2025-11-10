package umg.edu.mantenimiento.controller;

import org.springframework.web.bind.annotation.*;
import umg.edu.mantenimiento.model.OrdenTrabajo;
import umg.edu.mantenimiento.service.OrdenTrabajoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
public class    OrdenTrabajoController {

    private final OrdenTrabajoService service;

    public OrdenTrabajoController(OrdenTrabajoService service) {
        this.service = service;
    }

    @GetMapping
    public List<OrdenTrabajo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Optional<OrdenTrabajo> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public OrdenTrabajo guardar(@RequestBody OrdenTrabajo orden) {
        return service.guardar(orden);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
