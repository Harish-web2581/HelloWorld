package com.hjproject.helloworld;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Earth extends SuperModel {
        private Integer id;
        private String creatuer;
        private String type;
        private String country;
        private Set<String> stringSet;
        private People people;
}
