USE Task13;

CREATE TABLE medicine_categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL
);

ALTER TABLE medicines ADD expiry_date DATE;

RENAME TABLE medicine_categories TO categories;

TRUNCATE TABLE categories;

DROP TABLE categories;
