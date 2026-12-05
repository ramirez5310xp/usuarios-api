USE usuariosdb;
GO

CREATE TABLE dbo.productos (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion VARCHAR(500),
    precio DECIMAL(10,2),
    stock INT,
    tipo_producto VARCHAR(50)
);
GO
