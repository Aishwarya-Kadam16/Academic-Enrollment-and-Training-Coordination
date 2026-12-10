package com.academic.academicenrollment.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "batchTrainer")
public class BatchTrainer
{
    @EmbeddedId
    private BatchTrainerId batchTrainerId;

    @MapsId("batchId")
    @ManyToOne
    @JoinColumn(name = "batchId")
    private Batch batch;

    @MapsId("trainerId")
    @ManyToOne
    @JoinColumn(name = "trainerId")
    private Trainer trainer;
}
