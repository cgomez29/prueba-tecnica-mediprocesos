CREATE DATABASE mediprocesos;

USE mediprocesos;

-- Eliminar tablas si existen
DROP TABLE IF EXISTS Users;
DROP TABLE IF EXISTS Employee;

-- =========================
-- Table: Employee
-- =========================
CREATE TABLE Employee (
    EmployeeId INT IDENTITY(1,1) PRIMARY KEY,

    FirstName VARCHAR(100) NOT NULL,

    LastName VARCHAR(100) NOT NULL,

    BirthDate DATE NOT NULL,

    Gender CHAR(1) NOT NULL
        CHECK (Gender IN ('M', 'F')),

    IdentificationNumber VARCHAR(50) NOT NULL UNIQUE
);


-- =========================
-- Table: Users
-- =========================
CREATE TABLE Users(
    UserId INT IDENTITY(1,1) PRIMARY KEY,

    Username VARCHAR(50) NOT NULL UNIQUE,

    Password VARCHAR(255) NOT NULL,
);
