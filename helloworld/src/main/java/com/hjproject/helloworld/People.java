package com.hjproject.helloworld;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class People {
        String name;
        String count;
        Map<String, Integer> xCount;
        List<?> countryPeople = new ArrayList<>();
}
