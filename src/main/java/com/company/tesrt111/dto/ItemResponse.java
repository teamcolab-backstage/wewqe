package com.company.tesrt111.dto;

import com.company.tesrt111.model.Item;
import com.company.tesrt111.model.ItemStatus;
import lombok.Builder;
import lombok.Value;

import java.time.Instant;

/** Immutable response representation of an Item. */
@Value
@Builder
public class ItemResponse {

    String id;
    String name;
    String description;
    ItemStatus status;
    Instant createdAt;
    Instant updatedAt;

    /** Factory method — maps an Item domain entity to this response DTO. */
    public static ItemResponse from(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .status(item.getStatus())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build();
    }
}
