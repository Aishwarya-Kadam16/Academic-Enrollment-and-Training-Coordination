package com.academic.academicenrollment.entity;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class BatchTrainerId implements Serializable
{
    private Integer batchId;
    private Integer trainerId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BatchTrainerId that = (BatchTrainerId) o;
        return Objects.equals(batchId, that.batchId) && Objects.equals(trainerId, that.trainerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batchId, trainerId);
    }
}
