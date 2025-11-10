package umg.edu.mantenimiento.service;

import org.springframework.stereotype.Service;
import umg.edu.mantenimiento.model.OrdenTrabajo;
import umg.edu.mantenimiento.repository.OrdenTrabajoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OrdenTrabajoService {

    private final OrdenTrabajoRepository repository;

    public OrdenTrabajoService(OrdenTrabajoRepository repository) {
        this.repository = repository;
    }

    public List<OrdenTrabajo> listar() {
        return repository.findAll();
    }

    public Optional<OrdenTrabajo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public OrdenTrabajo guardar(OrdenTrabajo orden) {
        return repository.save(orden);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

