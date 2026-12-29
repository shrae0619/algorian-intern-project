USE Task13;

SELECT * FROM medicines WHERE price > 50;
SELECT * FROM medicines WHERE price < 100;
SELECT * FROM medicines WHERE price >= 40;
SELECT * FROM medicines WHERE price <= 80;
SELECT * FROM medicines WHERE price = 40;
SELECT * FROM medicines WHERE price <> 40;

SELECT * FROM medicines WHERE price BETWEEN 20 AND 100;

SELECT * FROM medicines WHERE medicine_name IN ('Dolo 360', 'Paracetamol');

SELECT * FROM medicines WHERE medicine_name NOT IN ('Dolo 360', 'Paracetamol');

SELECT * FROM medicines WHERE manufacturer IS NULL;

SELECT * FROM medicines WHERE manufacturer IS NOT NULL;

SELECT * FROM medicines WHERE medicine_name LIKE 'Dolo%';

