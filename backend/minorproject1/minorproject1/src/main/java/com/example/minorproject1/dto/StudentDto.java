package com.example.minorproject1.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class StudentDto {
      private Integer id;
       private String name;
       private String email;
        private Integer  age;
         private Integer deptId;
}
