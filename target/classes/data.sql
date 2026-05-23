-- 1. Insertar Entrenadores
INSERT INTO entrenadores (nombre, apellido, edad, nacionalidad) VALUES ('Alberto', 'Gamero', 59, 'Colombiana');
INSERT INTO entrenadores (nombre, apellido, edad, nacionalidad) VALUES ('Hernan', 'Torres', 63, 'Colombiana');
INSERT INTO entrenadores (nombre, apellido, edad, nacionalidad) VALUES ('Pep', 'Guardiola', 53, 'Española');

-- 2. Insertar Asociaciones
INSERT INTO asociaciones (nombre, pais, presidente) VALUES ('Dimayor', 'Colombia', 'Fernando Jaramillo');
INSERT INTO asociaciones (nombre, pais, presidente) VALUES ('UEFA', 'Europa', 'Aleksander Ceferin');

-- 3. Insertar Clubes (¡Ahora con la columna nombre!)
INSERT INTO clubes (nombre, entrenador_id, asociacion_id) VALUES ('Millonarios FC', 1, 1);
INSERT INTO clubes (nombre, entrenador_id, asociacion_id) VALUES ('Manchester City', 3, 2);

-- 4. Insertar Jugadores asignados a sus respectivos clubes
INSERT INTO jugadores (nombre, apellido, numero, posicion, id_club) VALUES ('David', 'Silva', 14, 'Mediocampista', 1);
INSERT INTO jugadores (nombre, apellido, numero, posicion, id_club) VALUES ('Kevin', 'De Bruyne', 17, 'Volante', 2);