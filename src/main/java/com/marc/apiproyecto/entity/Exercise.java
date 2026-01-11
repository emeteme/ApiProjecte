package com.marc.apiproyecto.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "exercise")
public class Exercise {

    @Schema(description = "Identificador del ejercicio", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Nombre del ejercicio", example = "Hip Thrust")
    @NotBlank(message = "El nombre del ejercicio es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @Schema(description = "Músculo principal", example = "Glúteo")
    @Column
    private String musculo;

    @Schema(description = "Equipamiento", example = "Barra")
    @Column
    private String equipamiento;

    public Exercise() {}

    public Exercise(Integer id, String nombre, String musculo, String equipamiento) {
        this.id = id;
        this.nombre = nombre;
        this.musculo = musculo;
        this.equipamiento = equipamiento;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMusculo() { return musculo; }
    public void setMusculo(String musculo) { this.musculo = musculo; }

    public String getEquipamiento() { return equipamiento; }
    public void setEquipamiento(String equipamiento) { this.equipamiento = equipamiento; }
}