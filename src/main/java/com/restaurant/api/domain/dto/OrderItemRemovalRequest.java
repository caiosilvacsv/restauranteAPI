package com.restaurant.api.domain.dto;

import com.restaurant.api.domain.enums.TargetHalf;

public record OrderItemRemovalRequest(
    Long ingredientId,
    TargetHalf targetHalf
) {
}
