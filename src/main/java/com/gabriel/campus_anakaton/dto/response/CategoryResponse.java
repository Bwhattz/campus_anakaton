package com.gabriel.campus_anakaton.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gabriel.campus_anakaton.model.Category;

import java.util.Collections;
import java.util.List;

public record CategoryResponse(

        String name,

        @JsonIgnore
        List<EventResponse> eventResponse
) {
    public static CategoryResponse fromCategory(Category category) {

        final List<EventResponse> eventResponses = category.getEvents() != null ? category.getEvents().stream()
                .map(EventResponse::fromEvent)
                .toList() : Collections.emptyList();

        return new CategoryResponse(
                category.getName(),
                eventResponses
        );
    }
}
