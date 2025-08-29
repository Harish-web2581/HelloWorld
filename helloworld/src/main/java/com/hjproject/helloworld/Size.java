package com.hjproject.helloworld;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Size {
    private Long id;
    private String name;
    private BigDecimal sizeCountValue;
}
