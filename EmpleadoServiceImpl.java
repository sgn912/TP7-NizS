package com.apiRest.TP7_NizS.service;

import com.apiRest.TP7_NizS.dto.EmpleadoDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import com.apiRest.TP7_NizS.model.Empleado;
import com.apiRest.TP7_NizS.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repo;

    public EmpleadoServiceImpl(EmpleadoRepository repo) {
        this.repo = repo;
    }

    private EmpleadoDTO toDto(Empleado e) {
        return new EmpleadoDTO(e.getId(), e.getNombre(), e.getApellido(), e.getPuesto(), e.getSalario());
    }

    private Empleado toEntity(EmpleadoDTO dto) {
        return new Empleado(dto.getId(), dto.getNombre(), dto.getApellido(), dto.getPuesto(), dto.getSalario());
    }

    // Guardar empleado (con validación)
    @Override
    public EmpleadoDTO guardarEmpleado(EmpleadoDTO dto) throws Exception {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new Exception("El campo 'nombre' del empleado es obligatorio.");
        }
        Empleado saved = repo.save(toEntity(dto));
        return toDto(saved);
    }

    // Obtener empleado por ID (con manejo de excepción personalizada)
    @Override
    public EmpleadoDTO obtenerEmpleadoPorId(Long id) throws RecursoNoEncontradoException {
        Empleado e = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado no encontrado con ID: " + id));
        return toDto(e);
    }

    // Obtener todos
    @Override
    public List<EmpleadoDTO> obtenerEmpleados() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    // Actualizar
    @Override
    public EmpleadoDTO actualizarEmpleado(Long id, EmpleadoDTO dto) throws RecursoNoEncontradoException {
        Empleado existente = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado no encontrado con ID: " + id));

        existente.setNombre(dto.getNombre());
        existente.setApellido(dto.getApellido());
        existente.setPuesto(dto.getPuesto());
        existente.setSalario(dto.getSalario());

        return toDto(repo.save(existente));
    }

    // Eliminar empleado por ID
    @Override
    public void eliminarEmpleadoPorId(Long id) throws RecursoNoEncontradoException {
        if (!repo.existsById(id)) {
            throw new RecursoNoEncontradoException("No se puede eliminar: empleado no encontrado con ID: " + id);
        }
        repo.deleteById(id);
    }

    // Buscar por puesto (personalizado)
    @Override
    public List<EmpleadoDTO> obtenerPorPuesto(String puesto) {
        return repo.findByPuesto(puesto).stream().map(this::toDto).collect(Collectors.toList());
    }
}
