package com.marc.apiproyecto.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity(name = "set_entity")
public class SetEntity {

    @Schema(description = "Identificador de la serie", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "workout_exercise_id", nullable = false)
    private WorkoutExercise workoutExercise;

    @Schema(description = "Numero de la serie", example = "1")
    @Column
    private Integer numeroSerie;

    @Schema(description = "Peso usado", example = "120.5")
    @Column
    private Double peso;

    @Schema(description = "Repeticiones realizadas", example = "8")
    @Column
    private Integer repeticiones;

    @Schema(description = "RIR", example = "1")
    @Column
    private Integer rir;

    public SetEntity() {}

    public SetEntity(Integer id, WorkoutExercise workoutExercise, Integer numeroSerie,
                     Double peso, Integer repeticiones, Integer rir) {
        this.id = id;
        this.workoutExercise = workoutExercise;
        this.numeroSerie = numeroSerie;
        this.peso = peso;
        this.repeticiones = repeticiones;
        this.rir = rir;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public WorkoutExercise getWorkoutExercise() { return workoutExercise; }
    public void setWorkoutExercise(WorkoutExercise workoutExercise) { this.workoutExercise = workoutExercise; }

    public Integer getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(Integer numeroSerie) { this.numeroSerie = numeroSerie; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Integer getRepeticiones() { return repeticiones; }
    public void setRepeticiones(Integer repeticiones) { this.repeticiones = repeticiones; }

    public Integer getRir() { return rir; }
    public void setRir(Integer rir) { this.rir = rir; }
}
