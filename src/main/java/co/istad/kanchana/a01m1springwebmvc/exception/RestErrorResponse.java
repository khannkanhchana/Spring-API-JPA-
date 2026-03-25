package co.istad.kanchana.a01m1springwebmvc.exception;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.AssertFalse;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;


@Builder
public record RestErrorResponse(

        String message,
        Integer code,
        String status,
        Instant timestamp,
        Object errorDetail
) {

}
