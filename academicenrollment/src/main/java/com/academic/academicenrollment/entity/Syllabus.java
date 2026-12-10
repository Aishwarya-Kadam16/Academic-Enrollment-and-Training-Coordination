package com.academic.academicenrollment.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "syllabus")
public class Syllabus
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer syllabusId;
    private String topicName;
    private Integer topicOrder;

    @ManyToOne
    @JoinColumn(name = "courseId")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "trainerId")
    private Trainer trainer;
}
