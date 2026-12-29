USE Task13;

INSERT INTO medicines (medicine_name, manufacturer, price, quantity) VALUES ('Paracetamol', 'ABC Pharma', 25.00, 100);

SELECT * FROM medicines;

UPDATE medicines SET price = 30.00, quantity = 150 WHERE medicine_id = 3;

DELETE FROM medicines WHERE medicine_id = 3;
