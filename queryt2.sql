DROP DATABASE IF EXISTS CLINICA_VIDA;
CREATE DATABASE CLINICA_VIDA;
USE CLINICA_VIDA;

CREATE TABLE paciente (
    id_paciente INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    dni CHAR(8) NOT NULL,
    telefono VARCHAR(15)
);

CREATE TABLE medico (
    id_medico INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL
);

CREATE TABLE cita (
    id_cita INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    costo DECIMAL(10,2) NOT NULL,
    id_paciente INT,
    id_medico INT,
    CONSTRAINT fk_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
    CONSTRAINT fk_medico FOREIGN KEY (id_medico) REFERENCES medico(id_medico)
);

INSERT INTO paciente (nombres, dni, telefono) VALUES 
('Juan Perez', '12345678', '987654321'),
('Maria Garcia', '87654321', '912308678'),
('Roberto Carlos', '12764321', '912315678'),
('Pedro Pablo kuczynski', '8874321', '912345898'),
('Keiko señoraK', '87654321', '912315628');


INSERT INTO medico (nombres, especialidad) VALUES 
('Carlos Hurtado', 'Cardiologia'),
('Ana Torres', 'Pediatria'),
('Robert Chavez', 'Traumatologo'),
('Estela Quispituca', 'Biologo'),
('Michael God', 'Medicina');

INSERT INTO cita (fecha, costo, id_paciente, id_medico) VALUES 
('2026-02-14', 150.00, 1, 1),
('2026-02-15', 200.00, 2, 2),
('2026-03-17', 350.00, 1, 1),
('2026-04-11', 400.00, 2, 2),
('2026-05-12', 230.00, 1, 1);
