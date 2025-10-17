package com.apiRest.TP7_NizS.controller;

import com.apiRest.TP7_NizS.dto.EmpleadoDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import com.apiRest.TP7_NizS.service.EmpleadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    // GET - Mostrar todos los empleados
    @GetMapping
    public ResponseEntity<List<EmpleadoDTO>> getAll() {
        return ResponseEntity.ok(empleadoService.getAll());
    }

    // POST - Guardar nuevo empleado
    @PostMapping
    public ResponseEntity<?> create(@RequestBody EmpleadoDTO dto) {
        try {
            EmpleadoDTO nuevo = empleadoService.create(dto);
            return ResponseEntity.status(201).body(nuevo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET /{id} - Buscar empleado por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(empleadoService.getById(id));
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // POST /cargo - Buscar empleados por cargo
    @PostMapping("/cargo")
    public ResponseEntity<List<EmpleadoDTO>> getByPuesto(@RequestBody String puesto) {
        return ResponseEntity.ok(empleadoService.getByPuesto(puesto));
    }

    // PUT /{id} - Actualizar empleado por ID
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EmpleadoDTO dto) {
        try {
            return ResponseEntity.ok(empleadoService.update(id, dto));
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // DELETE /{id} - Eliminar empleado
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            empleadoService.delete(id);
            return ResponseEntity.ok("Empleado eliminado correctamente");
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
