package com.apiRest.TP7_NizS.controller;

import com.apiRest.TP7_NizS.dto.ClienteDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import com.apiRest.TP7_NizS.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // GET - Mostrar todos los clientes
    @GetMapping
    public ResponseEntity<List<ClienteDTO>> getAll() {
        return ResponseEntity.ok(clienteService.getAll());
    }

    // POST - Crear cliente
    @PostMapping
    public ResponseEntity<?> create(@RequestBody ClienteDTO dto) {
        ClienteDTO nuevo = clienteService.create(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    // GET /{id} - Buscar cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(clienteService.getById(id));
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // PUT /{id} - Actualizar cliente por ID
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ClienteDTO dto) {
        try {
            return ResponseEntity.ok(clienteService.update(id, dto));
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // DELETE /{id} - Eliminar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            clienteService.delete(id);
            return ResponseEntity.ok("Cliente eliminado correctamente");
        } catch (RecursoNoEncontradoException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
