package com.restaurant.api.domain.dto;

import com.restaurant.api.domain.entity.OrderItemModification;
import com.restaurant.api.domain.enums.ModificationType;
import com.restaurant.api.domain.enums.TargetHalf;

public record KitchenModificationResponse(
    String ingredients,
    ModificationType type,
    Integer quantity,
    TargetHalf targetHalf
) {
  public static KitchenModificationResponse fromEntity(OrderItemModification modification) {
    return new KitchenModificationResponse(
        modification.getIngredient().getName(),
        modification.getModificationType(),
        modification.getQuantity(),
        modification.getTargetHalf() != null ? modification.getTargetHalf() : TargetHalf.WHOLE
    );
  }
}
