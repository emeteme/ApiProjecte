package com.marc.apiproyecto.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "workout_exercise")
public class WorkoutExercise {

    @Schema(description = "Identificador", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Workout asociado")
    @NotNull(message = "El workout es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id", nullable = false)
    private Workout workout;

    @Schema(description = "Ejercicio asociado")
    @NotNull(message = "El ejercicio es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Schema(description = "Orden del ejercicio", example = "1")
    @Min(value = 1, message = "El orden debe ser mayor a 0")
    @Column
    private Integer orden;

    @JsonIgnore
    @Schema(hidden = true)
    @OneToMany(mappedBy = "workoutExercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SetEntity> sets = new ArrayList<>();

    public WorkoutExercise() {}

    public WorkoutExercise(Integer id, Workout workout, Exercise exercise, Integer orden) {
        this.id = id;
        this.workout = workout;
        this.exercise = exercise;
        this.orden = orden;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Workout getWorkout() { return workout; }
    public void setWorkout(Workout workout) { this.workout = workout; }

    public Exercise getExercise() { return exercise; }
    public void setExercise(Exercise exercise) { this.exercise = exercise; }

    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }

    public List<SetEntity> getSets() { return sets; }
    public void setSets(List<SetEntity> sets) { this.sets = sets; }
}