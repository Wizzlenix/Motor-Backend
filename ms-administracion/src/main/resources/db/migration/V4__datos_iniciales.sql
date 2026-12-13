
INSERT INTO categorias (id, nombre, descripcion, imagen_url) VALUES
(1, 'Seguridad y Eléctrico', 'Baterías, cargadores, escáneres y seguridad para tu auto.', NULL),
(2, 'Motor', 'Filtros, bujías, correas y todo para el corazón del auto.', NULL),
(3, 'Frenos', 'Pastillas, discos y líquidos para frenar con seguridad.', NULL),
(4, 'Suspensión', 'Amortiguadores, resortes y dirección para un andar firme.', NULL),
(5, 'Neumáticos', 'Neumáticos y llantas para cada tipo de camino.', NULL),
(6, 'Iluminación', 'Faros, ampolletas y luces LED para ver y ser visto.', NULL),
(7, 'Aceites y Fluidos', 'Lubricantes, refrigerantes y aditivos de calidad.', NULL),
(8, 'Accesorios', 'Detalles, protección y confort para tu vehículo.', NULL);

INSERT INTO productos (id, codigo, nombre, descripcion, precio, stock, stock_critico, es_oferta, precio_oferta, imagen_url, img2, img3, categoria_id) VALUES
(1, 'ELE-001', 'Batería Automotriz 12V 60Ah', 'Batería libre de mantención de 12V y 60Ah con alto poder de arranque en frío para autos sedán y hatchback.', 79990, 12, 3, FALSE, NULL, '/img/productos/ACC-003.jpg', NULL, NULL, 1),
(2, 'ELE-002', 'Escáner Automotriz OBD2 Bluetooth', 'Escáner de diagnóstico OBD2 compatible con celular para leer y borrar códigos de falla del motor en segundos.', 24990, 20, 5, TRUE, 19990, '/img/productos/ACC-006.jpg', NULL, NULL, 1),
(3, 'ELE-003', 'Cargador Arrancador Portátil 12V', 'Partidor de batería portátil 12V con linterna LED y salidas USB de emergencia para no quedar varado.', 54990, 14, 4, FALSE, NULL, '/img/productos/NEU-009.jpg', NULL, NULL, 1),
(4, 'ELE-004', 'Kit Cables de Puenteo 600A', 'Cables pasa corriente de 600A con pinzas aisladas de cobre reforzado y bolso de transporte.', 16990, 25, 6, FALSE, NULL, '/img/productos/ACC-009.jpg', NULL, NULL, 1),
(5, 'MOT-001', 'Filtro de Aceite Alta Eficiencia', 'Filtro de aceite de alta retención de partículas, compatible con la mayoría de motores bencineros. Protege el motor en cada cambio de aceite.', 3490, 60, 15, FALSE, NULL, '/img/productos/MOT-001.jpg', NULL, NULL, 2),
(6, 'MOT-002', 'Kit de 4 Bujías de Iridio', 'Set de 4 bujías de iridio de larga duración que mejoran el encendido, la eficiencia de combustible y la respuesta del motor.', 28990, 35, 10, TRUE, 24990, '/img/productos/MOT-002.jpg', NULL, NULL, 2),
(7, 'MOT-003', 'Correa de Distribución con Tensor', 'Kit de correa de distribución con tensor y polea. Reposición recomendada según el kilometraje indicado por el fabricante.', 54990, 18, 5, FALSE, NULL, '/img/productos/MOT-003.jpg', NULL, NULL, 2),
(8, 'MOT-004', 'Filtro de Aire de Motor', 'Filtro de aire de alto flujo que protege el motor del polvo y mejora la combustión. Reemplazo simple y rápido.', 12990, 40, 10, FALSE, NULL, '/img/productos/MOT-004.jpg', NULL, NULL, 2),
(9, 'FRE-001', 'Pastillas de Freno Cerámicas Delanteras', 'Juego de pastillas cerámicas delanteras de frenado silencioso, bajo polvo y excelente respuesta en seco y mojado.', 29990, 30, 8, TRUE, 24990, '/img/productos/FRE-001.jpg', NULL, NULL, 3),
(10, 'FRE-002', 'Discos de Freno Ventilados (par)', 'Par de discos de freno ventilados que disipan mejor el calor y ofrecen una frenada estable y segura.', 69990, 14, 4, FALSE, NULL, '/img/productos/FRE-002.jpg', NULL, NULL, 3),
(11, 'FRE-003', 'Líquido de Frenos DOT 4 1L', 'Líquido de frenos DOT 4 de alto punto de ebullición para sistemas hidráulicos de frenado. Envase de 1 litro.', 6990, 50, 12, FALSE, NULL, '/img/productos/FRE-003.jpg', NULL, NULL, 3),
(12, 'FRE-004', 'Kit de Pastillas Traseras', 'Kit de pastillas traseras con accesorios de montaje para una instalación completa y duradera.', 22990, 25, 6, FALSE, NULL, '/img/productos/FRE-004.jpg', NULL, NULL, 3),
(13, 'SUS-001', 'Amortiguador Delantero a Gas (unidad)', 'Amortiguador delantero a gas que mejora la estabilidad y el confort de marcha. Precio por unidad.', 59990, 16, 4, FALSE, NULL, '/img/productos/SUS-001.jpg', NULL, NULL, 4),
(14, 'SUS-002', 'Resortes Helicoidales Delanteros (par)', 'Par de resortes helicoidales delanteros de alta resistencia para recuperar la altura y el comportamiento original.', 79990, 10, 3, TRUE, 69990, '/img/productos/SUS-002.jpg', NULL, NULL, 4),
(15, 'SUS-003', 'Rótula de Dirección', 'Rótula de dirección de acero forjado que devuelve precisión y firmeza al manejo.', 18990, 22, 6, FALSE, NULL, '/img/productos/SUS-003.jpg', NULL, NULL, 4),
(16, 'SUS-004', 'Barra Estabilizadora con Gomas', 'Barra estabilizadora con gomas incluidas que reduce el balanceo en curvas y mejora la seguridad.', 34990, 12, 3, FALSE, NULL, '/img/productos/SUS-004.jpg', NULL, NULL, 4),
(17, 'NEU-001', 'Neumático 185/65 R15 Turismo', 'Neumático de turismo con buen agarre y bajo consumo, pensado para autos compactos y de uso urbano.', 49990, 32, 8, FALSE, NULL, '/img/productos/NEU-001.jpg', NULL, NULL, 5),
(18, 'NEU-002', 'Neumático 205/55 R16 All-Season', 'Neumático para todas las estaciones con dibujo optimizado para mojado y larga duración.', 69990, 24, 6, TRUE, 59990, '/img/productos/NEU-002.jpg', NULL, NULL, 5),
(19, 'NEU-003', 'Llanta de Aleación 15" (unidad)', 'Llanta de aleación liviana de 15 pulgadas, resistente y de diseño deportivo. Precio por unidad.', 89990, 12, 4, FALSE, NULL, '/img/productos/NEU-003.jpg', NULL, NULL, 5),
(20, 'NEU-004', 'Kit de Reparación de Pinchazos', 'Kit de emergencia para reparar pinchazos en ruta, con sellador, parches y herramientas básicas.', 12990, 30, 8, FALSE, NULL, '/img/productos/NEU-004.jpg', NULL, NULL, 5),
(21, 'ILU-001', 'Kit Ampolletas LED H7 (par)', 'Par de ampolletas LED H7 de alta luminosidad y larga vida útil. Instalación directa.', 24990, 40, 10, TRUE, 19990, '/img/productos/ILU-001.jpg', NULL, NULL, 6),
(22, 'ILU-002', 'Faro Delantero Derecho', 'Faro delantero derecho de reemplazo, con regulación incluida y óptica clara para mejor visibilidad nocturna.', 89990, 8, 2, FALSE, NULL, '/img/productos/ILU-002.jpg', NULL, NULL, 6),
(23, 'ILU-003', 'Barra LED Todo Terreno 50 cm', 'Barra LED de 50 cm resistente al agua, ideal para 4x4, camionetas y recorridos nocturnos.', 39990, 15, 4, FALSE, NULL, '/img/productos/ILU-003.jpg', NULL, NULL, 6),
(24, 'ILU-004', 'Luces Diurnas DRL Universales', 'Kit de luces diurnas LED universales que aumentan tu visibilidad y dan un toque moderno al frente del auto.', 17990, 28, 7, FALSE, NULL, '/img/productos/ILU-004.jpg', NULL, NULL, 6),
(25, 'ACE-001', 'Aceite Sintético 5W-30 4L', 'Aceite 100% sintético 5W-30 que protege el motor en frío y en calor y extiende los intervalos de cambio. Envase de 4 litros.', 32990, 45, 10, TRUE, 27990, '/img/productos/ACE-001.jpg', NULL, NULL, 7),
(26, 'ACE-002', 'Aceite Semisintético 10W-40 4L', 'Aceite semisintético 10W-40 para motores con kilometraje medio y alto. Envase de 4 litros.', 24990, 38, 10, FALSE, NULL, '/img/productos/ACE-002.jpg', NULL, NULL, 7),
(27, 'ACE-003', 'Refrigerante Anticongelante 50/50 5L', 'Refrigerante listo para usar, protege el sistema de enfriamiento contra el sobrecalentamiento y la corrosión. Envase de 5 litros.', 11990, 36, 8, FALSE, NULL, '/img/productos/ACE-003.jpg', NULL, NULL, 7),
(28, 'ACE-004', 'Aditivo Limpia Inyectores', 'Aditivo para combustible que limpia inyectores y cámara de combustión, mejorando el rendimiento del motor.', 8990, 55, 12, FALSE, NULL, '/img/productos/ACE-004.jpg', NULL, NULL, 7),
(29, 'ACC-001', 'Set de Alfombras de Goma 4 piezas', 'Set de 4 alfombras de goma antideslizantes, fáciles de limpiar y resistentes a la humedad.', 19990, 30, 8, FALSE, NULL, '/img/productos/ACC-001.jpg', NULL, NULL, 8),
(30, 'ACC-002', 'Set Cubre Asientos Universal', 'Set de cubre asientos universal que protege la tapicería y suma confort en cada viaje.', 39990, 18, 5, TRUE, 32990, '/img/productos/ACC-002.jpg', NULL, NULL, 8),
(31, 'ACC-003', 'Cargador USB Doble para Auto', 'Cargador de encendedor con dos puertos USB de carga rápida para tu celular y otros dispositivos.', 6990, 60, 15, FALSE, NULL, '/img/productos/ACC-003.jpg', NULL, NULL, 8),
(32, 'ACC-004', 'Soporte de Celular para Tablero', 'Soporte de celular ajustable para tablero o parabrisas, firme y compatible con distintos tamaños.', 9990, 45, 10, FALSE, NULL, '/img/productos/ACC-004.jpg', NULL, NULL, 8),
(33, 'ELE-005', 'Inversor de Corriente 12V a 220V', 'Inversor de corriente para auto de 300W con toma 220V y puerto USB para cargar notebooks y equipos en viaje.', 34990, 15, 4, FALSE, NULL, '/img/productos/ACC-003.jpg', NULL, NULL, 1),
(34, 'ELE-006', 'Cámara Dashcam Full HD 1080p', 'Cámara de grabación continua para parabrisas con visión nocturna y sensor de impacto automático.', 49990, 12, 3, TRUE, 42990, '/img/productos/ACC-006.jpg', NULL, NULL, 1),
(35, 'ELE-007', 'Set de Fusibles Automotrices 120 pzas', 'Caja organizadora con 120 fusibles estándar y mini de distintos amperajes con extractor incluido.', 7990, 40, 10, FALSE, NULL, '/img/productos/ACC-009.jpg', NULL, NULL, 1),
(36, 'ELE-008', 'Radio Multimedia Pantalla Táctil 7"', 'Radio 2 DIN con pantalla táctil de 7 pulgadas, Bluetooth, USB, entrada de cámara de retroceso y espejo de pantalla.', 89990, 10, 3, FALSE, NULL, '/img/productos/ACC-006.jpg', NULL, NULL, 1),
(37, 'ELE-009', 'Monitor de Presión de Neumáticos TPMS', 'Kit inalámbrico con 4 sensores externos y pantalla solar para monitorear presión y temperatura en tiempo real.', 36990, 16, 4, FALSE, NULL, '/img/productos/NEU-010.jpg', NULL, NULL, 1),
(38, 'ELE-010', 'Traba Volante Antirrobo de Acero', 'Barra bloqueadora antirrobo de acero endurecido ajustable con cerradura de seguridad y dos llaves.', 21990, 22, 5, FALSE, NULL, '/img/productos/ACC-009.jpg', NULL, NULL, 1),
(39, 'NEU-005', 'Neumático 195/55 R15 Deportivo', 'Neumático de perfil bajo con buen agarre en curvas y respuesta precisa en la dirección. Ideal para autos compactos deportivos.', 54990, 28, 8, FALSE, NULL, '/img/productos/NEU-005.jpg', NULL, NULL, 5),
(40, 'NEU-006', 'Neumático 225/65 R17 SUV', 'Neumático para SUV con dibujo asimétrico, buena adherencia en mojado y baja resistencia a la rodadura.', 89990, 20, 6, TRUE, 79990, '/img/productos/NEU-006.jpg', NULL, NULL, 5),
(41, 'NEU-007', 'Neumático 265/70 R16 Todo Terreno', 'Neumático todo terreno de tacos profundos y flancos reforzados, para camionetas y recorridos exigentes.', 119990, 16, 4, FALSE, NULL, '/img/productos/NEU-007.jpg', NULL, NULL, 5),
(42, 'NEU-008', 'Llanta de Aleación 17" (unidad)', 'Llanta de aleación de 17 pulgadas, liviana y resistente, con diseño de 5 rayos. Precio por unidad.', 109990, 10, 3, FALSE, NULL, '/img/productos/NEU-008.jpg', NULL, NULL, 5),
(43, 'NEU-009', 'Inflador Portátil Digital 12V', 'Inflador portátil de 12V con manómetro digital y apagado automático al llegar a la presión programada.', 27990, 30, 8, FALSE, NULL, '/img/productos/NEU-009.jpg', NULL, NULL, 5),
(44, 'NEU-010', 'Medidor de Presión Digital', 'Medidor digital de presión de neumáticos con pantalla iluminada, preciso y fácil de usar.', 8990, 45, 10, FALSE, NULL, '/img/productos/NEU-010.jpg', NULL, NULL, 5),
(45, 'ACC-005', 'Organizador de Maletero Plegable', 'Organizador plegable con compartimentos y base antideslizante para mantener el maletero ordenado.', 17990, 25, 6, FALSE, NULL, '/img/productos/ACC-005.jpg', NULL, NULL, 8),
(46, 'ACC-006', 'Cámara de Retroceso con Pantalla', 'Kit de cámara de retroceso con pantalla de 4,3 pulgadas y líneas guía, para estacionar con seguridad.', 44990, 14, 4, TRUE, 39990, '/img/productos/ACC-006.jpg', NULL, NULL, 8),
(47, 'ACC-007', 'Aspiradora Portátil para Auto 12V', 'Aspiradora de mano de 12V con cable largo y accesorios para limpiar asientos, alfombras y rincones.', 19990, 22, 6, FALSE, NULL, '/img/productos/ACC-007.jpg', NULL, NULL, 8),
(48, 'ACC-008', 'Cubre Volante Cuero Sintético', 'Cubre volante de cuero sintético antideslizante que mejora el agarre y protege el volante.', 12990, 35, 8, FALSE, NULL, '/img/productos/ACC-008.jpg', NULL, NULL, 8),
(49, 'ACC-009', 'Kit de Seguridad Vial', 'Kit con triángulos reflectantes, chaleco, botiquín y linterna para estar preparado ante una emergencia.', 24990, 20, 5, FALSE, NULL, '/img/productos/ACC-009.jpg', NULL, NULL, 8),
(50, 'ACC-010', 'Sensor de Estacionamiento Trasero', 'Kit de 4 sensores de estacionamiento con alerta sonora y pantalla, fácil de instalar.', 29990, 18, 5, FALSE, NULL, '/img/productos/ACC-010.jpg', NULL, NULL, 8);

INSERT INTO usuarios (id, nombre, apellidos, correo, password, rol, telefono, direccion_defecto) VALUES
(1, 'Administrador', 'MotorHub', 'admin@gmail.com', 'admin', 'ADMIN', '+56911223344', 'Av. Providencia 1234'),
(2, 'Vendedor', 'Uno', 'vendedor1@gmail.com', 'vend.2026', 'VENDEDOR', NULL, NULL),
(3, 'Carlos', 'Mendoza', 'carlos.mendoza@gmail.com', 'carlos123', 'CLIENTE', '+56987654321', 'Av. Las Condes 1234, Depto 401, Las Condes'),
(4, 'Valentina', 'Rojas', 'valentina.rojas@gmail.com', 'valen2026', 'CLIENTE', '+56976543210', 'Calle Los Olivos 567, Maipú');

INSERT INTO ordenes (id, numero_orden, fecha, total, estado, usuario_id, calle, departamento, region, comuna, indicaciones, metodo_pago) VALUES
(1, '#20261105', '2026-11-05 14:30:00', 140960, 'PAGADO', 3, 'Av. Las Condes 1234', 'Depto 401', 'Región Metropolitana de Santiago', 'Las Condes', 'Dejar en conserjería.', 'TARJETA_DEBITO');

INSERT INTO detalle_orden (id, orden_id, producto_id, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 9, 1, 24990, 24990),
(2, 1, 25, 2, 27990, 55980),
(3, 1, 18, 1, 59990, 59990);

INSERT INTO blogs (id, titulo, contenido, fecha_publicacion, autor, imagen_url) VALUES
(1, '5 señales de que debes cambiar tus pastillas de freno', 'Los chirridos al frenar, la vibración del pedal, una mayor distancia de frenado o el testigo encendido en el tablero son avisos de que las pastillas están llegando a su límite. Revisarlas a tiempo evita dañar los discos y mantiene tu seguridad. Si dudas, pide una inspección en un taller de confianza.', '2026-11-02', 'Equipo MotorHub', '/img/blog/blog-1.jpg'),
(2, 'Cómo elegir el aceite correcto para tu motor', 'La viscosidad recomendada por el fabricante está en el manual del vehículo. Los aceites sintéticos protegen mejor en frío y duran más, mientras que los semisintéticos son una buena opción para motores con más kilometraje. Respeta siempre los intervalos de cambio indicados.', '2026-11-09', 'Equipo MotorHub', '/img/blog/blog-2.jpg'),
(3, 'Guía rápida: cuándo cambiar tus neumáticos', 'Revisa la profundidad del dibujo, la presión y posibles grietas o deformaciones. Los indicadores de desgaste del propio neumático te avisan cuando debes reemplazarlo. Rotar los neumáticos periódicamente ayuda a que se desgasten de forma pareja.', '2026-11-16', 'Equipo MotorHub', '/img/blog/blog-3.jpg'),
(4, 'Mantención preventiva: el checklist de cada 10.000 km', 'Aceite y filtro, filtro de aire, nivel de refrigerante y líquido de frenos, presión de neumáticos, estado de luces y revisión de frenos. Una mantención al día reduce fallas inesperadas y cuida el valor de tu auto.', '2026-11-23', 'Equipo MotorHub', '/img/blog/blog-4.jpg');
