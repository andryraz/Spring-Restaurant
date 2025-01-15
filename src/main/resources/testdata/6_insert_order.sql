INSERT INTO public."Orders" (reference, date)
VALUES
('CMD001', '2025-03-21 12:00:00'),
('CMD002', '2025-03-21 13:30:00');

INSERT INTO public.order_statut (status, date, id_order)
VALUES
('CRÉÉ', '2025-03-21 12:00:00', 1),
('CONFIRMÉ', '2025-03-21 12:05:00', 1),
('EN_PRÉPARATION', '2025-03-21 12:15:00', 1),

('CRÉÉ', '2025-03-21 13:30:00', 2),
('CONFIRMÉ', '2025-03-21 13:35:00', 2);

INSERT INTO public.dish_order (quantity, id_dish, id_order)
VALUES
(2, 1, 1),
(1, 2, 1),
(3, 1, 2);

INSERT INTO public.DishOrderStatut (orderStatut, date, id_dishOrder)
VALUES
('CONFIRMÉ', '2025-03-21 12:05:00', 1),
('EN_PRÉPARATION', '2025-03-21 12:20:00', 1),
('TERMINÉ', '2025-03-21 12:45:00', 1),

('CONFIRMÉ', '2025-03-21 12:05:00', 2),
('EN_PRÉPARATION', '2025-03-21 12:25:00', 2),

('CONFIRMÉ', '2025-03-21 13:35:00', 3);
