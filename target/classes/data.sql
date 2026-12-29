INSERT INTO projects (name, description, repository_url, demo_url)
SELECT sample.name, sample.description, sample.repository_url, sample.demo_url
FROM (VALUES
    ('GitCV', 'Currículum web con un catálogo de proyectos, estudios y habilidades.',
        'https://example.com/repos/gitcv', 'https://example.com/demos/gitcv'),
    ('Gestor de tareas', 'Aplicación para organizar tareas por prioridad y fecha de vencimiento.',
        'https://example.com/repos/gestor-tareas', 'https://example.com/demos/gestor-tareas'),
    ('API de biblioteca', 'API REST para consultar libros y registrar préstamos.',
        'https://example.com/repos/biblioteca', NULL)
) AS sample (name, description, repository_url, demo_url)
WHERE NOT EXISTS (
    SELECT 1 FROM projects WHERE projects.name = sample.name
);

INSERT INTO studies (institution, title, start_date, end_date, description)
SELECT sample.institution, sample.title, sample.start_date, sample.end_date, sample.description
FROM (VALUES
    ('Universidad de Ejemplo', 'Grado en Ingeniería Informática',
        DATE '2020-09-01', DATE '2024-06-30', 'Formación en programación, redes y bases de datos.'),
    ('Academia de Ejemplo', 'Curso de desarrollo web con Java',
        DATE '2024-09-02', DATE '2024-12-13', 'Desarrollo de APIs REST con Spring Boot y pruebas de integración.')
) AS sample (institution, title, start_date, end_date, description)
WHERE NOT EXISTS (
    SELECT 1 FROM studies
    WHERE studies.institution = sample.institution AND studies.title = sample.title
);

INSERT INTO skills (name, category, level)
SELECT sample.name, sample.category, sample.level
FROM (VALUES
    ('Java', 'Lenguajes', 'Avanzado'),
    ('Spring Boot', 'Frameworks', 'Intermedio'),
    ('SQL', 'Bases de datos', 'Intermedio'),
    ('Git', 'Control de versiones', 'Avanzado'),
    ('Docker', 'Herramientas', 'Básico')
) AS sample (name, category, level)
WHERE NOT EXISTS (
    SELECT 1 FROM skills WHERE skills.name = sample.name
);
