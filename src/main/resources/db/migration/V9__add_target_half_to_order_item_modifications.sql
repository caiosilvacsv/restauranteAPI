-- ==============================================================================
-- Migração V9: Adiciona target_half em order_item_modifications
-- Permite especificar se a adição/retirada de ingrediente aplica-se à pizza inteira
-- (WHOLE) ou apenas à primeira/segunda metade (FIRST / SECOND) em pizzas meio-a-meio.
-- ==============================================================================

ALTER TABLE order_item_modifications
  ADD COLUMN IF NOT EXISTS target_half VARCHAR(10) NOT NULL DEFAULT 'WHOLE';
