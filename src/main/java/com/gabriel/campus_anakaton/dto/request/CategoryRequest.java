package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryRequest(

        @NotBlank(message = "O nome da categoria precisa ser obrigátorio")
        String name
) {
    public Category toEntity() {

        return Category.builder()
                .name(this.name())
                .build();
    }
}
