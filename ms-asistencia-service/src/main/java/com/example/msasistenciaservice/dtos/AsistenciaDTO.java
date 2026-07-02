package com.example.msasistenciaservice.dtos;

import com.example.msasistenciaservice.models.Asistencia;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AsistenciaDTO {
    private Long asistenciaId;
    private Long registroId;
    private Long participantId;
    private Long eventoId;
    private String codigoQr;
    private Asistencia.EstadoAsistencia estado;
    private LocalDateTime fechaEntrada;
    private String observaciones;
}
