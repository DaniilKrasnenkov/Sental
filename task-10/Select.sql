SELECT model, speed, hd FROM PC WHERE price<500;
SELECT DISTINCT maker FROM Product WHERE type = 'Printer';
SELECT model, ram, screen FROM Laptop WHERE price>1000;
SELECT * FROM Printer WHERE color = 'y';
SELECT model, speed, hd FROM PC WHERE cd IN ('12x', '24x') AND price < 600;
SELECT maker, speed FROM Laptop JOIN Product using (model) WHERE hd >= 100;
SELECT model, COALESCE(PC.price, Laptop.price, Printer.price) AS price FROM Product
LEFT JOIN PC USING (model) LEFT JOIN Laptop USING (model) LEFT JOIN Printer USING (model) WHERE maker = 'B';
SELECT maker FROM Product WHERE type = 'PC' EXCEPT SELECT maker FROM Product WHERE type = 'Laptop';
SELECT DISTINCT maker FROM Product JOIN PC USING (model) WHERE speed >= 450;
SELECT model, price FROM Printer WHERE price = (SELECT MAX(price) FROM Printer);
SELECT AVG(speed) FROM PC;
SELECT AVG(speed) FROM Laptop WHERE price > 1000;
SELECT AVG(speed) FROM PC JOIN Product using(model) WHERE maker = 'A';
SELECT speed, AVG(price)FROM PC GROUP BY speed;
SELECT hd FROM PC GROUP BY hd HAVING COUNT(*) >=2;
SELECT DISTINCT p1.model, p2.model, p1.speed, p1.ram FROM PC p1 JOIN PC p2 ON p1.speed = p2.speed AND p1.ram = p2.ram WHERE p1.model > p2.model;
SELECT type, model, speed FROM Laptop JOIN Product USING (model) WHERE speed < (SELECT MIN(speed) FROM PC);
SELECT DISTINCT maker, price FROM Printer JOIN Product USING (model) WHERE color = 'y' AND price = (SELECT MIN(price) FROM Printer WHERE color = 'y');
SELECT maker, AVG(screen) FROM Laptop JOIN Product USING (model) GROUP BY maker;
SELECT maker, COUNT(DISTINCT model) FROM Product WHERE type = 'PC' GROUP BY maker HAVING COUNT(DISTINCT model) >= 3;
SELECT maker, MAX(price) FROM PC JOIN Product USING (model) GROUP BY maker;
SELECT speed, AVG(price) FROM PC WHERE speed > 600 GROUP BY speed;
SELECT maker FROM PC JOIN Product USING (model) WHERE speed >= 750 INTERSECT SELECT maker FROM Laptop JOIN Product USING (model) WHERE speed >= 750;
WITH prices AS (SELECT model, price FROM PC UNION ALL SELECT model, price FROM Laptop UNION ALL SELECT model, price FROM Printer)
SELECT DISTINCT model FROM prices WHERE price = (SELECT MAX(price) FROM prices);
SELECT maker FROM Printer JOIN Product USING (model) INTERSECT SELECT maker FROM PC
JOIN Product USING (model) WHERE ram = (SELECT MIN(ram) FROM PC) AND speed = (SELECT MAX(speed) FROM PC WHERE ram = (SELECT MIN(ram) FROM PC));