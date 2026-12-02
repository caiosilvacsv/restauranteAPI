package com.restaurant.api.domain.dto;

import java.util.List;
import java.util.Set;

public record OrderItemRequest(
    Long productId,
    Long secondProductId,
    Long sizeId,
    Integer quantity,
    String note,
    String notesFirstHalf,
    String notesSecondHalf,
    Set<Long> addIngredients,
    Set<Long> removeIngredients,
    List<OrderItemAdditionRequest> additions,
    List<OrderItemRemovalRequest> removals
) {
  public OrderItemRequest(
      Long productId,
      Long secondProductId,
      Long sizeId,
      Integer quantity,
      String note,
      String notesFirstHalf,
      String notesSecondHalf,
      Set<Long> addIngredients,
      Set<Long> removeIngredients
  ) {
    this(productId, secondProductId, sizeId, quantity, note, notesFirstHalf, notesSecondHalf,
        addIngredients, removeIngredients, null, null);
  }
}
