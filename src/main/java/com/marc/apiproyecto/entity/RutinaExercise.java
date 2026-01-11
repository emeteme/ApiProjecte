package com.marc.apiproyecto.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "rutina_exercise")
public class RutinaExercise {

    @Schema(description = "Identificador", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Rutina asociada")
    @NotNull(message = "La rutina es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rutina_id", nullable = false)
    private Rutina rutina;

    @Schema(description = "Ejercicio asociado")
    @NotNull(message = "El ejercicio es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Schema(description = "Orden del ejercicio", example = "1")
    @Min(value = 1, message = "El orden debe ser mayor a 0")
    @Column
    private Integer orden;

    @Schema(description = "Series objetivo", example = "3")
    @Min(value = 1, message = "Las series deben ser mayor a 0")
    @Column(name = "series_objetivo")
    private Integer seriesObjetivo;

    @Schema(description = "Repeticiones objetivo", example = "8")
    @Min(value = 1, message = "Las repeticiones deben ser mayor a 0")
    @Column(name = "reps_objetivo")
    private Integer repsObjetivo;

    public RutinaExercise() {}

    public RutinaExercise(Integer id, Rutina rutina, Exercise exercise,
                          Integer orden, Integer seriesObjetivo, Integer repsObjetivo) {
        this.id = id;
        this.rutina = rutina;
        this.exercise = exercise;
        this.orden = orden;
        this.seriesObjetivo = seriesObjetivo;
        this.repsObjetivo = repsObjetivo;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Rutina getRutina() { return rutina; }
    public void setRutina(Rutina rutina) { this.rutina = rutina; }

    public Exercise getExercise() { return exercise; }
    public void setExercise(Exercise exercise) { this.exercise = exercise; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public Integer getSeriesObjetivo() { return seriesObjetivo; }
    public void setSeriesObjetivo(Integer seriesObjetivo) { this.seriesObjetivo = seriesObjetivo; }

    public Integer getRepsObjetivo() { return repsObjetivo; }
    public void setRepsObjetivo(Integer repsObjetivo) { this.repsObjetivo = repsObjetivo; }
}