package com.academic.academicenrollment.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "courseTrainer")
public class CourseTrainer
{
    @EmbeddedId
    private CourseTrainerId courseTrainerId;

    @MapsId("courseId")
    @ManyToOne
    @JoinColumn(name = "course_Id")
    private Course course;

    @MapsId("trainerId")
    @ManyToOne
    @JoinColumn(name = "trainer_Id")
    private Trainer trainer;
}
