USE proyectosdb;

-- ============================================================
-- 1. ESTADOS
-- ============================================================

INSERT INTO status (status_name) VALUES
                                     ('Pendiente'),
                                     ('En desarrollo'),
                                     ('Finalizado'),
                                     ('Cancelado');


-- ============================================================
-- 2. TECNOLOGÍAS
-- ============================================================

INSERT INTO technologies (tech_name) VALUES
                                         ('Java'),
                                         ('Spring Boot'),
                                         ('MySQL'),
                                         ('JavaScript'),
                                         ('HTML'),
                                         ('CSS'),
                                         ('Python'),
                                         ('Docker');


-- ============================================================
-- 3. PROGRAMADORES
-- ============================================================

INSERT INTO developers
(dev_name, dev_surname, email, linkedin_url, github_url)
VALUES
    ('Alejandro', 'Ocaña', 'alejandro@gmail.com',
     'https://linkedin.com/in/alejandro-ocana',
     'https://github.com/alejandro'),

    ('Carlos', 'García', 'carlos@gmail.com',
     'https://linkedin.com/in/carlos-garcia',
     'https://github.com/carlosgarcia'),

    ('Laura', 'Martínez', 'laura@gmail.com',
     'https://linkedin.com/in/laura-martinez',
     'https://github.com/lauramartinez'),

    ('David', 'López', 'david@gmail.com',
     'https://linkedin.com/in/david-lopez',
     'https://github.com/davidlopez'),

    ('Marta', 'Fernández', 'marta@gmail.com',
     'https://linkedin.com/in/marta-fernandez',
     'https://github.com/martafernandez');


-- ============================================================
-- 4. PROYECTOS
-- ============================================================

INSERT INTO projects
(project_name, description, start_date, end_date,
 repository_url, demo_url, picture, status_id)
VALUES

    ('Echoes Of The Shadow',
     'Videojuego RPG medieval desarrollado en Unity con C#.',
     '2026-09-01', NULL,
     'https://github.com/alejandro/EchoesOfTheShadow',
     NULL, 'images/echoes.png', 2),

    ('Gestor de Tareas',
     'Aplicación para gestionar tareas y organizar proyectos.',
     '2026-01-10', '2026-03-15',
     'https://github.com/carlos/gestor-tareas',
     'https://demo.com/gestor-tareas',
     'images/tareas.png', 3),

    ('Tienda Online',
     'Aplicación web de comercio electrónico con gestión de productos.',
     '2026-02-01', NULL,
     'https://github.com/laura/tienda-online',
     'https://demo.com/tienda',
     'images/tienda.png', 2),

    ('API REST Usuarios',
     'API REST para administrar usuarios y gestionar sus datos.',
     '2026-04-01', '2026-05-20',
     'https://github.com/david/api-usuarios',
     NULL, 'images/api.png', 3),

    ('Sistema Biblioteca',
     'Aplicación para gestionar préstamos y devoluciones de libros.',
     '2026-06-01', NULL,
     'https://github.com/marta/sistema-biblioteca',
     NULL, 'images/biblioteca.png', 1),

    ('Red Social',
     'Plataforma web para compartir publicaciones e interactuar con otros usuarios.',
     '2026-07-01', NULL,
     'https://github.com/carlos/red-social',
     'https://demo.com/red-social',
     'images/redsocial.png', 2);


-- ============================================================
-- 5. TECNOLOGÍAS UTILIZADAS EN PROYECTOS
-- ============================================================

INSERT INTO technologies_used_in_projects
(technologies_tech_id, projects_project_id)
VALUES
    (1, 1),
    (3, 1),

    (1, 2),
    (2, 2),
    (3, 2),

    (4, 3),
    (5, 3),
    (6, 3),
    (3, 3),

    (1, 4),
    (2, 4),
    (3, 4),

    (1, 5),
    (3, 5),

    (4, 6),
    (5, 6),
    (6, 6);


-- ============================================================
-- 6. PROGRAMADORES ASIGNADOS A PROYECTOS
-- ============================================================

INSERT INTO developers_worked_on_projects
(developers_dev_id, projects_project_id)
VALUES
    (1, 1),

    (2, 2),
    (3, 2),

    (1, 3),
    (3, 3),
    (5, 3),

    (4, 4),
    (2, 4),

    (1, 5),
    (5, 5),

    (2, 6),
    (3, 6),
    (4, 6);


-- ============================================================
-- 7. CONSULTAS DE COMPROBACIÓN
-- ============================================================

-- Mostrar todos los proyectos y sus estados
SELECT p.project_name, p.description, s.status_name
FROM projects p
         INNER JOIN status s ON p.status_id = s.status_id;


-- Mostrar proyectos y sus tecnologías
SELECT p.project_name, t.tech_name
FROM projects p
         INNER JOIN technologies_used_in_projects tp
                    ON p.project_id = tp.projects_project_id
         INNER JOIN technologies t
                    ON tp.technologies_tech_id = t.tech_id;


-- Mostrar proyectos y sus programadores
SELECT p.project_name, d.dev_name, d.dev_surname
FROM projects p
         INNER JOIN developers_worked_on_projects dp
                    ON p.project_id = dp.projects_project_id
         INNER JOIN developers d
                    ON dp.developers_dev_id = d.dev_id;


-- Mostrar toda la información de un proyecto
SELECT
    p.project_name,
    p.description,
    s.status_name,
    GROUP_CONCAT(DISTINCT t.tech_name) AS technologies,
    GROUP_CONCAT(DISTINCT CONCAT(d.dev_name, ' ', d.dev_surname)) AS developers
FROM projects p
         LEFT JOIN status s
                   ON p.status_id = s.status_id
         LEFT JOIN technologies_used_in_projects tp
                   ON p.project_id = tp.projects_project_id
         LEFT JOIN technologies t
                   ON tp.technologies_tech_id = t.tech_id
         LEFT JOIN developers_worked_on_projects dp
                   ON p.project_id = dp.projects_project_id
         LEFT JOIN developers d
                   ON dp.developers_dev_id = d.dev_id
WHERE p.project_id = 1
GROUP BY p.project_id;