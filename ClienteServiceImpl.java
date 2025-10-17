package com.apiRest.TP7_NizS.service;

import com.apiRest.TP7_NizS.dto.ClienteDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import com.apiRest.TP7_NizS.model.Cliente;
import com.apiRest.TP7_NizS.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repo;

    public ClienteServiceImpl(ClienteRepository repo) {
        this.repo = repo;
    }

    private ClienteDTO toDto(Cliente c) {
        return new ClienteDTO(c.getId(), c.getNombre(), c.getApellido(), c.getEmail(), c.getTelefono());
    }

    private Cliente toEntity(ClienteDTO dto) {
        return new Cliente(dto.getId(), dto.getNombre(), dto.getApellido(), dto.getEmail(), dto.getTelefono());
    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO dto) {
        Cliente saved = repo.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public ClienteDTO obtenerClientePorId(Long id) throws RecursoNoEncontradoException {
        Cliente c = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id));
        return toDto(c);
    }

    @Override
    public List<ClienteDTO> obtenerTodos() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public ClienteDTO actualizarCliente(Long id, ClienteDTO dto) throws RecursoNoEncontradoException {
        Cliente existente = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id));

        existente.setNombre(dto.getNombre());
        existente.setApellido(dto.getApellido());
        existente.setEmail(dto.getEmail());
        existente.setTelefono(dto.getTelefono());

        return toDto(repo.save(existente));
    }

    @Override
    public void eliminarClientePorId(Long id) throws RecursoNoEncontradoException {
        if (!repo.existsById(id)) {
            throw new RecursoNoEncontradoException("No se puede eliminar: cliente no encontrado con ID: " + id);
        }
        repo.deleteById(id);
    }
}
