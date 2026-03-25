package co.istad.kanchana.a01m1springwebmvc.dto;

import java.math.BigDecimal;

public record ProductDto(

        String name,
        BigDecimal price,
        Boolean status
) {
}
