USE Task13;
CREATE TABLE manufacturers (
    manufacturer_id INT PRIMARY KEY AUTO_INCREMENT,
    manufacturer_name VARCHAR(100) UNIQUE NOT NULL
);
ALTER TABLE medicines ADD COLUMN manufacturer_id INT;
ALTER TABLE medicines ADD CONSTRAINT fk_medicine_manufacturer FOREIGN KEY (manufacturer_id) REFERENCES manufacturers(manufacturer_id);
