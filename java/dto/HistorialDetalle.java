package dto;

import lombok.Data;

@Data
public class HistorialDetalle {

    private Integer idHistorial;
    private Integer idCita;
    private String estado;        
    private String diagnostico;
    private String tratamiento;
    private String observaciones;

}
