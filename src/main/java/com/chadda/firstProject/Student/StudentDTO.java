package com.chadda.firstProject.Student;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record StudentDTO(

          @NotEmpty(message = "Name is mandatory")
          String name,

          @NotEmpty(message = "Lastname is mandatory")
          String lastname,
          @Min(value = 18,message = "You should be 18 or more ")
          int age

) {
}
