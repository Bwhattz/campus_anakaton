package com.gabriel.workshop_api.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gabriel.workshop_api.model.Category;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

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
