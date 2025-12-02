-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS reservation_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE reservation_db;

-- 创建BUS表
CREATE TABLE IF NOT EXISTS BUS (
    location VARCHAR(255) PRIMARY KEY,
    price INT NOT NULL,
    numBus INT NOT NULL,
    numAvail INT NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建CUSTOMERS表
CREATE TABLE IF NOT EXISTS CUSTOMERS (
    custName VARCHAR(255) PRIMARY KEY,
    custID VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建FLIGHTS表
CREATE TABLE IF NOT EXISTS FLIGHTS (
    flightNum VARCHAR(255) PRIMARY KEY,
    price INT NOT NULL,
    numSeats INT NOT NULL,
    numAvail INT NOT NULL,
    FromCity VARCHAR(255) NOT NULL,
    ArivCity VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建HOTELS表
CREATE TABLE IF NOT EXISTS HOTELS (
    location VARCHAR(255) PRIMARY KEY,
    price INT NOT NULL,
    numRooms INT NOT NULL,
    numAvail INT NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建RESERVATIONS表
CREATE TABLE IF NOT EXISTS RESERVATIONS (
    resvKey VARCHAR(255) PRIMARY KEY,
    custName VARCHAR(255) NOT NULL,
    resvType INT NOT NULL,
    FOREIGN KEY (custName) REFERENCES CUSTOMERS(custName)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入示例数据
-- 插入BUS数据
INSERT INTO BUS (location, price, numBus, numAvail) VALUES
('北京-上海', 300, 10, 10),
('上海-杭州', 150, 20, 20),
('广州-深圳', 100, 30, 30);

-- 插入CUSTOMERS数据
INSERT INTO CUSTOMERS (custName, custID) VALUES
('张三', 'C001'),
('李四', 'C002'),
('王五', 'C003');

-- 插入FLIGHTS数据
INSERT INTO FLIGHTS (flightNum, price, numSeats, numAvail, FromCity, ArivCity) VALUES
('CA1234', 800, 150, 150, '北京', '上海'),
('MU5678', 600, 200, 200, '上海', '广州'),
('CZ3456', 500, 180, 180, '广州', '深圳');

-- 插入HOTELS数据
INSERT INTO HOTELS (location, price, numRooms, numAvail) VALUES
('北京', 500, 100, 100),
('上海', 600, 150, 150),
('广州', 400, 120, 120);
