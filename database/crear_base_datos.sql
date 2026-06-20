-- ============================================================
-- Sistema de Gestión de Estudiantes ESFE ÁGAPE
-- Script de creación de Base de Datos - SQL Server
-- ============================================================

-- Crear la base de datos
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'ESFE_AGAPE_DB')
BEGIN
    CREATE DATABASE ESFE_AGAPE_DB;
END
GO

USE ESFE_AGAPE_DB;
GO

-- ============================================================
-- Tabla: Carreras
-- ============================================================
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Carreras' AND xtype='U')
BEGIN
    CREATE TABLE Carreras (
        id INT PRIMARY KEY IDENTITY(1,1),
        nombre NVARCHAR(100) NOT NULL,
        codigo NVARCHAR(10) NOT NULL UNIQUE,
        descripcion NVARCHAR(255) NULL,
        estado BIT DEFAULT 1
    );
END
GO

-- ============================================================
-- Tabla: Estudiantes
-- ============================================================
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Estudiantes' AND xtype='U')
BEGIN
    CREATE TABLE Estudiantes (
        id INT PRIMARY KEY IDENTITY(1,1),
        nombre_completo NVARCHAR(150) NOT NULL,
        carnet NVARCHAR(20) NOT NULL UNIQUE,
        anio_academico NVARCHAR(20) NOT NULL,
        id_carrera INT NOT NULL,
        fecha_registro DATETIME DEFAULT GETDATE(),
        CONSTRAINT FK_Estudiantes_Carreras 
            FOREIGN KEY (id_carrera) REFERENCES Carreras(id)
    );
END
GO

-- ============================================================
-- Datos iniciales: Carreras de ESFE ÁGAPE
-- ============================================================
IF NOT EXISTS (SELECT * FROM Carreras)
BEGIN
    INSERT INTO Carreras (nombre, codigo, descripcion) VALUES
    (N'Técnico en Ingeniería de Desarrollo de Software', N'TIDS', N'Formación en desarrollo de aplicaciones y sistemas de software'),
    (N'Técnico en Ingeniería Eléctrica', N'TIE', N'Formación en sistemas eléctricos e instalaciones'),
    (N'Técnico en Gestión y Desarrollo Turístico', N'TGDT', N'Formación en gestión turística y hospitalidad'),
    (N'Técnico en Mercadeo', N'TM', N'Formación en estrategias de marketing y ventas');
END
GO

-- ============================================================
-- Procedimiento: Obtener estadísticas del dashboard
-- ============================================================
IF EXISTS (SELECT * FROM sys.procedures WHERE name = 'sp_ObtenerEstadisticas')
    DROP PROCEDURE sp_ObtenerEstadisticas;
GO

CREATE PROCEDURE sp_ObtenerEstadisticas
AS
BEGIN
    SELECT 
        (SELECT COUNT(*) FROM Estudiantes) AS total_estudiantes,
        (SELECT COUNT(*) FROM Estudiantes WHERE id_carrera = 1) AS estudiantes_software,
        (SELECT COUNT(*) FROM Estudiantes WHERE id_carrera = 2) AS estudiantes_electrica,
        (SELECT COUNT(*) FROM Estudiantes WHERE id_carrera = 3) AS estudiantes_turismo,
        (SELECT COUNT(*) FROM Estudiantes WHERE id_carrera = 4) AS estudiantes_mercadeo;
END
GO

PRINT 'Base de datos ESFE_AGAPE_DB creada exitosamente.';
PRINT 'Tablas creadas: Carreras, Estudiantes';
PRINT 'Datos iniciales insertados en Carreras.';
GO
