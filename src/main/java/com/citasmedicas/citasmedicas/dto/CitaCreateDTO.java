    package com.citasmedicas.citasmedicas.dto;

    import lombok.Data;

    @Data
    public class CitaCreateDTO {

        private Long idPaciente;
        private Long idDoctor;

        private String fecha; // o LocalDate si tu entity lo usa
        private String hora;  // o LocalTime si tu entity lo usa

        private String motivo;
    }

