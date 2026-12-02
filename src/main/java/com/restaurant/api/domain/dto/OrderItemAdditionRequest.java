package com.restaurant.api.domain.dto;

import com.restaurant.api.domain.enums.TargetHalf;

public record OrderItemAdditionRequest(
    Long ingredientId,
    Integer quantity,
    TargetHalf targetHalf
) {
}
