package com.apiRest.TP7_NizS.repository;

import com.apiRest.TP7_NizS.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    // Método personalizado para buscar empleados por su cargo
    List<Empleado> findByPuesto(String puesto);
}
