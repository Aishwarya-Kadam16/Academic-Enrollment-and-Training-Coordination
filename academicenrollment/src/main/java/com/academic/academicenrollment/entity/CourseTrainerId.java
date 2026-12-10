package com.academic.academicenrollment.entity;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class CourseTrainerId implements Serializable
{
    private Integer courseId;
    private Integer trainerId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CourseTrainerId that = (CourseTrainerId) o;
        return Objects.equals(courseId, that.courseId) && Objects.equals(trainerId, that.trainerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId, trainerId);
    }
}
