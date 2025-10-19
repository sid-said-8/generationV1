package com.new1c.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenerationDto {

    @NotEmpty
    @Size(min=3,message="Name should be minimum 2 letters")
    private String name;

    @Email
    private String email;

    @Size(min=10,max=10,message="Mobile no. should be 10 digits")
    private String mobile;

}