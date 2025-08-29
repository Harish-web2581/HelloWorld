package com.hjproject.helloworld;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum LivingBeing {
    HUMAN_BEING("Indian", "American", "African"), ANIMAL, BIRDS("Bermuda", "Bermuda");

    public static List<LivingBeing> living = Stream.of(values()).collect(Collectors.toList());

    List<String> livingName = new ArrayList<>();

    LivingBeing(String... str) {
        if (str != null && str.length > 0) {
            for (String s : str) {
                this.livingName.add(s);
            }
        }
    }

    public List<String> getLivingName() {
        return livingName;
    }

}