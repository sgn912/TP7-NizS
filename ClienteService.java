package com.apiRest.TP7_NizS.service;

import com.apiRest.TP7_NizS.dto.ClienteDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import java.util.List;

public interface ClienteService {
    ClienteDTO guardarCliente(ClienteDTO dto);
    ClienteDTO obtenerClientePorId(Long id) throws RecursoNoEncontradoException;
    List<ClienteDTO> obtenerTodos();
    ClienteDTO actualizarCliente(Long id, ClienteDTO dto) throws RecursoNoEncontradoException;
    void eliminarClientePorId(Long id) throws RecursoNoEncontradoException;
}
