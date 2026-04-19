-- V2__seed_admin.sql
-- Crear usuario admin por defecto
-- Password: Admin123! (BCrypt hash)

INSERT INTO users (email, password_hash, first_name, last_name, enabled)
VALUES ('admin@cuidalink.es', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Admin', 'CuidaLink', TRUE);

INSERT INTO user_roles (user_id, role)
VALUES (LAST_INSERT_ID(), 'ADMIN');
