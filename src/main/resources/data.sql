MERGE INTO users (id, name) KEY(id) VALUES (1, 'test');

INSERT INTO orders (price, date, user_id) VALUES (120.0, '2026-01-10', 1);

INSERT INTO orders (price, date, user_id) VALUES (80.0, '2026-02-05', 1);
INSERT INTO orders (price, date, user_id) VALUES (150.0, '2026-02-20', 1);
INSERT INTO orders (price, date, user_id) VALUES (45.0, '2026-03-15', 1);