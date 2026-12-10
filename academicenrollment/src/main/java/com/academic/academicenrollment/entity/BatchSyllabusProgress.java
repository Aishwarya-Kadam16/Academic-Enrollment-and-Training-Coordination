package com.academic.academicenrollment.entity;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "batchSyllabusProgress")
public class BatchSyllabusProgress
{
    private String completionStatus;

    @EmbeddedId
    private BatchSyllabusProgressId batchSyllabusProgressId;

    @MapsId("batchId")
    @ManyToOne
    @JoinColumn(name = "batchId")
    private Batch batch;

    @MapsId("syllabusId")
    @ManyToOne
    @JoinColumn(name = "syllabusId")
    private Syllabus syllabus;

}
