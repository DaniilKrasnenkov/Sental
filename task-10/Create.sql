Create TABLE Product(
	maker varchar(20) NOT NULL,
	model varchar(20) PRIMARY KEY,
	type varchar(20) NOT NULL
);

CREATE TABLE PC (
    model VARCHAR(20) NOT NULL REFERENCES Product(model),
    code VARCHAR(20) PRIMARY KEY,
    speed INTEGER NOT NULL,
    ram INTEGER NOT NULL,
    hd INTEGER NOT NULL,
    cd VARCHAR(20) NOT NULL,
    price NUMERIC(10, 2)
);

CREATE TABLE Laptop (
    code VARCHAR(20) PRIMARY KEY,
    model VARCHAR(20) NOT NULL REFERENCES Product(model),
    speed INTEGER NOT NULL,
    ram INTEGER NOT NULL,
    hd INTEGER NOT NULL,
    screen NUMERIC(4, 1) NOT NULL,
    price NUMERIC(10, 2)
);

CREATE TABLE Printer (
    code VARCHAR(20) PRIMARY KEY,
    model VARCHAR(20) NOT NULL REFERENCES Product(model),
    color CHAR(1) NOT NULL CHECK (color IN ('y', 'n')),
    type VARCHAR(10) NOT NULL CHECK (type IN ('Laser', 'Jet', 'Matrix')),
    price NUMERIC(10, 2)
);


INSERT INTO Product (maker , model, type) VALUES
('A', '101', 'PC'),
('A', '102', 'PC'),
('A', '103', 'PC'),
('B', '104', 'PC'),
('B', '201', 'Laptop'),
('C', '202', 'Laptop'),
('A', '301', 'Printer'),
('B', '302', 'Printer'),
('C', '303', 'Printer');

INSERT INTO PC (code, model, speed, ram , hd, cd, price) VALUES
('1', '101', 800, 128, 80, '12x', 450),
('2', '102', 800, 128, 80, '24x', 550),
('3', '103', 500, 128, 40, '4x', 600),
('4', '104', 900, 256, 120, '24x', 850);

INSERT INTO Laptop  (code, model, speed, ram, hd, screen, price) VALUES
('1', '201', 900, 256, 120, 15.6, 1200),
('2', '202', 350, 128, 60, 14.0, 750);

INSERT INTO Printer (code, model, color, type, price) VALUES
('1', '301', 'y', 'Jet', 95),
('2', '302', 'y', 'Laser', 150),
('3', '303', 'n', 'Matrix', 210);





