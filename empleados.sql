CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    primer_nombre VARCHAR(100) NOT NULL,
    segundo_nombre VARCHAR(100),
    apellido_paterno VARCHAR(100) NOT NULL,
    apellido_materno VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    sexo VARCHAR(30) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    puesto VARCHAR(30) NOT NULL,
    fecha_alta TIMESTAMP DEFAULT CURRENT_TIMESTAMP(),
    estado BOOLEAN NOT NULL
);
