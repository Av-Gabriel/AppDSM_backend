-- 1. Tabla de Usuarios
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    nombre_usuario VARCHAR(50) UNIQUE NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    fecha_nacimiento DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Tabla de Categorías -- ALTER TABLE categories ADD COLUMN user_id BIGINT REFERENCES users(id);
CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    tipo VARCHAR(10) CHECK (tipo IN ('GASTO', 'INGRESO')) NOT NULL,
    icono VARCHAR(50),
    color VARCHAR(20),
    user_id BIGINT REFERENCES users(id)
);

-- 3. Tabla de Transacciones (Movimientos / Historial)
CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    monto DECIMAL(10, 2) NOT NULL,
    fecha TIMESTAMP NOT NULL,
    tipo VARCHAR(10) CHECK (tipo IN ('GASTO', 'INGRESO')) NOT NULL,
    descripcion TEXT,
    usuario_id BIGINT NOT NULL,
    categoria_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transaction_user FOREIGN KEY (usuario_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_transaction_category FOREIGN KEY (categoria_id) REFERENCES categories(id)
);

-- 4. Tabla de Presupuestos
CREATE TABLE budgets (
    id BIGSERIAL PRIMARY KEY,
    monto_limite DECIMAL(10, 2) NOT NULL,
    mes INT NOT NULL CHECK (mes BETWEEN 1 AND 12),
    anio INT NOT NULL,
    usuario_id BIGINT NOT NULL,
    categoria_id BIGINT NOT NULL,
    CONSTRAINT fk_budget_user FOREIGN KEY (usuario_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_budget_category FOREIGN KEY (categoria_id) REFERENCES categories(id)
);