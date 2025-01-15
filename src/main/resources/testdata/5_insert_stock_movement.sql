//INBOUND
INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (1, 3, 'IN', 100, 'U', '2025-02-01 08:00:00');


INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (2, 4, 'IN', 50, 'U', '2025-02-01 08:00:00');


INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (3, 1, 'IN', 10000, 'G', '2025-02-01 08:00:00');

INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (4, 2, 'IN', 20, 'L', '2025-02-01 08:00:00');


//OUTBOUND
INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (5, 3, 'OUT', 10, 'U', '2025-02-02 10:00:00');


INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (6, 3, 'OUT', 10, 'U', '2025-02-03 15:00:00');

INSERT INTO stock_movement (id, id_ingredient, movement_type, quantity, unit, creation_datetime)
VALUES (7, 4, 'OUT', 20, 'U', '2025-02-05 16:00:00');