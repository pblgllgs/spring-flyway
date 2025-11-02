package com.pblgllgs.flyway.models;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

/**
 * @author pblgl
 * Created on 08-11-2023
 */

@Getter
@Setter
public class Greeting {

    @NotBlank(message = "Msg can not be null")
    @Length(min = 4, max = 50, message = "4 - 25 caracteres")
    private String msg;
    @NotBlank(message = "From can not be null")
    private String from;
    @NotBlank(message = "To can not be null")
    private String to;
}
