package com.academic.academicenrollment.entity;
import jakarta.persistence.Embeddable;
import java.util.Objects;

import java.io.Serializable;

@Embeddable
public class BatchSyllabusProgressId implements Serializable
{
    private Integer batchId;
    private Integer syllabusId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BatchSyllabusProgressId that = (BatchSyllabusProgressId) o;
        return Objects.equals(batchId, that.batchId) && Objects.equals(syllabusId, that.syllabusId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batchId, syllabusId);
    }
}
