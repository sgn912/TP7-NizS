package com.apiRest.TP7_NizS.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String puesto;
    private Double salario;
}
