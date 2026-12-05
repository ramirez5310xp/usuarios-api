USE usuariosdb;
GO

CREATE TABLE dbo.usuarios (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(100),
    email VARCHAR(150),
    estado BIT,
    rol VARCHAR(20),
    pass VARCHAR(100)
);
GO
