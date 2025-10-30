-- Activar las claves foráneas (aunque no se usan aún, es buena práctica)
PRAGMA foreign_keys = ON;

-- ------------------------------------------------------------
-- Tabla principal: notes
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS notes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    content TEXT,
    created_at TEXT,
    updated_at TEXT
);

-- ------------------------------------------------------------
-- Índices opcionales para mejorar las búsquedas
-- ------------------------------------------------------------
CREATE INDEX IF NOT EXISTS idx_notes_created_at ON notes(created_at);
CREATE INDEX IF NOT EXISTS idx_notes_title ON notes(title);

-- ------------------------------------------------------------
-- Inserción de datos de ejemplo
-- ------------------------------------------------------------
INSERT INTO notes (title, content, created_at, updated_at)
VALUES 
('Lista de compras', 'Arroz\nLeche\nHuevos', '2025-10-28 19:42:00', '2025-10-28 19:42:00');

INSERT INTO notes (title, content, created_at, updated_at)
VALUES 
('Recordatorio - Pago', 'Pagar servicios antes del 5 de noviembre', '2025-10-29 08:15:23', '2025-10-29 08:15:23');

INSERT INTO notes (title, content, created_at, updated_at)
VALUES 
('Ideas proyecto', '1) Interfaz\n2) Base de datos\n3) Pruebas', '2025-10-30 14:05:00', '2025-10-30 14:05:00');

-- ------------------------------------------------------------
-- Consultas de prueba
-- ------------------------------------------------------------
-- Seleccionar todas las notas (ordenadas por fecha)
-- SELECT * FROM notes ORDER BY created_at DESC;

-- Actualizar una nota
-- UPDATE notes SET title = 'Nuevo título', content = 'Nuevo contenido', updated_at = datetime('now') WHERE id = 1;

-- Eliminar una nota
-- DELETE FROM notes WHERE id = 3;
