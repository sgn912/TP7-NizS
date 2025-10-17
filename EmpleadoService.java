package com.apiRest.TP7_NizS.service;

import com.apiRest.TP7_NizS.dto.EmpleadoDTO;
import com.apiRest.TP7_NizS.exception.RecursoNoEncontradoException;
import java.util.List;

public interface EmpleadoService {
    EmpleadoDTO guardarEmpleado(EmpleadoDTO dto) throws Exception;
    EmpleadoDTO obtenerEmpleadoPorId(Long id) throws RecursoNoEncontradoException;
    List<EmpleadoDTO> obtenerEmpleados();
    EmpleadoDTO actualizarEmpleado(Long id, EmpleadoDTO dto) throws RecursoNoEncontradoException;
    void eliminarEmpleadoPorId(Long id) throws RecursoNoEncontradoException;

    // método personalizado del punto anterior
    List<EmpleadoDTO> obtenerPorPuesto(String puesto);
}
