package com.sistema.academico.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AutenticacionRespuestaDTO {
    private String token;
    private String tipo = "Bearer";
    private Long id;
    private String nombre;
    private String email;
    private String rol;
}