package umg.edu.mantenimiento.service;

import org.springframework.stereotype.Service;
import umg.edu.mantenimiento.model.Tecnico;
import umg.edu.mantenimiento.repository.TecnicoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TecnicoService {

    private final TecnicoRepository tecnicoRepository;

    public TecnicoService(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    public List<Tecnico> listar() {
        return tecnicoRepository.findAll();
    }

    public Optional<Tecnico> buscarPorId(Long id) {
        return tecnicoRepository.findById(id);
    }

    public Tecnico guardar(Tecnico tecnico) {
        return tecnicoRepository.save(tecnico);
    }

    public void eliminar(Long id) {
        tecnicoRepository.deleteById(id);
    }
}
