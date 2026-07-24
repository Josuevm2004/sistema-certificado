-- ============================================
-- Base de datos: sistema_certificados
-- Motor: Azure SQL Database / SQL Server
-- ============================================

IF OBJECT_ID('dbo.certificados', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.certificados (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,

        -- Codigo unico generado por el backend
        codigo NVARCHAR(20) NOT NULL,

        -- Correlativo visible del certificado
        correlativo NVARCHAR(80) NULL,

        -- Datos de la institucion
        institucion_nombre NVARCHAR(255) NULL,
        institucion_partida NVARCHAR(100) NULL,
        institucion_direccion NVARCHAR(255) NULL,
        institucion_telefono NVARCHAR(50) NULL,
        institucion_correo NVARCHAR(150) NULL,
        institucion_logo_url NVARCHAR(500) NULL,

        -- Datos del ciudadano
        nombre_completo NVARCHAR(255) NOT NULL,
        dni NVARCHAR(20) NULL,

        -- Datos del terreno
        sector NVARCHAR(150) NULL,
        manzana NVARCHAR(50) NULL,
        lote NVARCHAR(50) NULL,
        area NVARCHAR(100) NULL,
        tipo_terreno NVARCHAR(80) NULL,
        medidas_texto NVARCHAR(120) NULL,

        -- Linderos
        lindero_norte NVARCHAR(255) NULL,
        lindero_sur NVARCHAR(255) NULL,
        lindero_este NVARCHAR(255) NULL,
        lindero_oeste NVARCHAR(255) NULL,

        -- Observaciones / texto adicional
        observaciones NVARCHAR(MAX) NULL,

        -- Lugar y fecha
        lugar NVARCHAR(150) NULL,
        fecha_certificado DATE NULL,

        -- Firmantes
        presidente_nombre NVARCHAR(200) NULL,
        secretario_nombre NVARCHAR(200) NULL,
        tesorero_nombre NVARCHAR(200) NULL,
        firmas_entidades NVARCHAR(120) NULL,

        -- Marca de agua
        marca_agua BIT NOT NULL CONSTRAINT DF_certificados_marca_agua DEFAULT 0,

        -- QR
        qr_url NVARCHAR(500) NULL,

        -- Fechas de auditoria
        fecha_creacion DATETIME2 NOT NULL CONSTRAINT DF_certificados_fecha_creacion DEFAULT SYSDATETIME(),
        fecha_actualizacion DATETIME2 NOT NULL CONSTRAINT DF_certificados_fecha_actualizacion DEFAULT SYSDATETIME(),

        CONSTRAINT UQ_certificados_codigo UNIQUE (codigo)
    );
END
GO

CREATE OR ALTER TRIGGER dbo.trg_certificados_fecha_actualizacion
ON dbo.certificados
AFTER UPDATE
AS
BEGIN
    SET NOCOUNT ON;

    UPDATE c
    SET fecha_actualizacion = SYSDATETIME()
    FROM dbo.certificados c
    INNER JOIN inserted i ON c.id = i.id;
END
GO
