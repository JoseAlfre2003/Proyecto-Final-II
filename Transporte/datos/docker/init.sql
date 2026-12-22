USE transportebd;

CREATE TABLE IF NOT EXISTS usuarios (
    cedula VARCHAR(20) PRIMARY KEY,
    usuario VARCHAR(100),
    edad VARCHAR(10),
    ruta VARCHAR(150),
    registro_de_pago VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS instituciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    institucion VARCHAR(150),
    cedula_usuario VARCHAR(20),
    destino_inicio VARCHAR(150),
    destino_final VARCHAR(150),
    horario VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS rutas (
    codigo_ruta VARCHAR(20) PRIMARY KEY,
    nombre_ruta VARCHAR(150),
    destino_inicio VARCHAR(150),
    destino_final VARCHAR(150),
    horario VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS asistencia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cedula_usuario VARCHAR(20),
    codigo_ruta VARCHAR(20),
    fecha VARCHAR(20),
    hora_abordaje VARCHAR(30),
    estado VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS contrato_pago (
    numero_contrato VARCHAR(20) PRIMARY KEY,
    cedula_usuario VARCHAR(20),
    monto_mensual VARCHAR(20),
    fecha_pago VARCHAR(30),
    estado_pago VARCHAR(100)
);

INSERT INTO usuarios (usuario, cedula, edad, ruta, registro_de_pago) VALUES
('Mateo Paredes', '1723456789', '14', 'Guamani - Av. Maldonado y Calle S51', 'Pagado a tiempo (hasta el 5)'),
('Sofia Villacis', '1724567890', '12', 'Caupicho - Av. Leonidas Dubles', 'Pagado a tiempo (hasta el 5)'),
('Sebastian Morales', '1725678901', '16', 'La Ecuatoriana - Av. Camilo Ponce Enriquez', 'Atrasado (paso el 5)'),
('Valentina Cedeno', '1726789012', '10', 'Quitumbe - Av. Lira Nan y Condor Nan', 'Pagado a tiempo (hasta el 5)'),
('Alejandro Zambrano', '1727890123', '15', 'Chillogallo - Av. Mariscal Sucre y Calle Buena Ventura', 'Pendiente (vencido)'),
('Camila Benitez', '1728901234', '11', 'Las Cuadras - Av. Rumichaca Nan', 'Pagado a tiempo (hasta el 5)'),
('Diego Espinosa', '1729012345', '17', 'Solanda - Av. Cardenal de la Torre y J', 'Atrasado (paso el 5)'),
('Lucia Andrade', '1730123456', '13', 'La Gatazo - Av. Teniente Hugo Ortiz', 'Pagado a tiempo (hasta el 5)'),
('Nicolas Guerrero', '1731234567', '9', 'Mayorista - Av. Ajavi y Calle Hernandez de Giron', 'Pendiente (vencido)'),
('Gabriela Salazar', '1732345678', '16', 'San Bartolo - Av. Maldonado y Calle Urdaneta', 'Pagado a tiempo (hasta el 5)');

INSERT INTO instituciones (institucion, cedula_usuario, destino_inicio, destino_final, horario) VALUES
('Unidad Educativa Central', '1723456789', 'Guamani - Av. Maldonado y Calle S51', 'Campus Principal', '06:30 - 14:00'),
('Instituto Tecnologico del Sur', '1724567890', 'Caupicho - Av. Leonidas Dubles', 'Sede Sur', '07:00 - 15:30');

INSERT INTO rutas (codigo_ruta, nombre_ruta, destino_inicio, destino_final, horario) VALUES
('R-01', 'Linea Sur 1 - Guamani', 'Guamani - Av. Maldonado y Calle S51', 'Campus Principal', '06:30 - 14:00'),
('R-02', 'Linea Sur 2 - Caupicho', 'Caupicho - Av. Leonidas Dubles', 'Sede Sur', '07:00 - 15:30'),
('R-03', 'Linea Sur 3 - La Ecuatoriana', 'La Ecuatoriana - Av. Camilo Ponce Enriquez', 'Unidad Educativa Central', '06:45 - 14:00'),
('R-04', 'Linea Sur 4 - Quitumbe', 'Quitumbe - Av. Lira Nan y Condor Nan', 'Unidad Educativa Central', '06:30 - 13:30'),
('R-05', 'Linea Sur 5 - Chillogallo', 'Chillogallo - Av. Mariscal Sucre y Calle Buena Ventura', 'Instituto Tecnologico del Sur', '07:00 - 15:00'),
('R-06', 'Linea Sur 6 - Las Cuadras', 'Las Cuadras - Av. Rumichaca Nan', 'Unidad Educativa Central', '06:40 - 14:00'),
('R-07', 'Linea Sur 7 - Solanda', 'Solanda - Av. Cardenal de la Torre y J', 'Instituto Tecnologico del Sur', '07:00 - 15:30'),
('R-08', 'Linea Sur 8 - La Gatazo', 'La Gatazo - Av. Teniente Hugo Ortiz', 'Unidad Educativa Central', '06:45 - 14:00'),
('R-09', 'Linea Sur 9 - Mayorista', 'Mayorista - Av. Ajavi y Calle Hernandez de Giron', 'Instituto Tecnologico del Sur', '07:00 - 15:00'),
('R-10', 'Linea Sur 10 - San Bartolo', 'San Bartolo - Av. Maldonado y Calle Urdaneta', 'Unidad Educativa Central', '06:30 - 14:00');

INSERT INTO asistencia (cedula_usuario, codigo_ruta, fecha, hora_abordaje, estado) VALUES
('1723456789', 'R-01', '2026-12-20', '06:32', 'Presente'),
('1724567890', 'R-02', '2026-12-20', '07:05', 'Presente'),
('1725678901', 'R-03', '2026-12-20', '06:58', 'Atrasado'),
('1726789012', 'R-04', '2026-12-20', '06:30', 'Presente'),
('1727890123', 'R-05', '2026-12-20', 'Sin registro', 'Ausente'),
('1728901234', 'R-06', '2026-12-20', '06:41', 'Presente'),
('1729012345', 'R-07', '2026-12-20', '07:15', 'Atrasado'),
('1730123456', 'R-08', '2026-12-20', '06:45', 'Presente'),
('1731234567', 'R-09', '2026-12-20', 'Sin registro', 'Ausente'),
('1732345678', 'R-10', '2026-12-20', '06:33', 'Presente');

INSERT INTO contrato_pago (numero_contrato, cedula_usuario, monto_mensual, fecha_pago, estado_pago) VALUES
('CTR-001', '1723456789', '$45.00', '2026-12-03', 'Pagado a tiempo (hasta el 5)'),
('CTR-002', '1724567890', '$45.00', '2026-12-05', 'Pagado a tiempo (hasta el 5)'),
('CTR-003', '1725678901', '$50.00', '2026-12-08', 'Atrasado (paso el 5)'),
('CTR-004', '1726789012', '$45.00', '2026-12-02', 'Pagado a tiempo (hasta el 5)'),
('CTR-005', '1727890123', '$50.00', 'Sin pago', 'Pendiente (vencido)'),
('CTR-006', '1728901234', '$45.00', '2026-12-04', 'Pagado a tiempo (hasta el 5)'),
('CTR-007', '1729012345', '$45.00', '2026-12-07', 'Atrasado (paso el 5)'),
('CTR-008', '1730123456', '$40.00', '2026-12-01', 'Pagado a tiempo (hasta el 5)'),
('CTR-009', '1731234567', '$45.00', 'Sin pago', 'Pendiente (vencido)'),
('CTR-010', '1732345678', '$40.00', '2026-12-05', 'Pagado a tiempo (hasta el 5)');
