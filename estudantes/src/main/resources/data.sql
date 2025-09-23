-- Dados iniciais para o banco de estudantes
INSERT INTO estudantes (nome, numero_matricula) VALUES 
('João Silva', '2024001'),
('Maria Santos', '2024002'),
('Pedro Oliveira', '2024003'),
('Ana Costa', '2024004'),
('Carlos Ferreira', '2024005'),
('Lucia Almeida', '2024006'),
('Roberto Lima', '2024007'),
('Fernanda Rocha', '2024008'),
('Diego Souza', '2024009'),
('Camila Pereira', '2024010');

-- Dados iniciais para matrículas
INSERT INTO matriculas (numero_matricula, codigo_disciplina, horario) VALUES 
('2024001', 'PROG001', 'A'),
('2024001', 'BD001', 'A'),
('2024002', 'PROG001', 'C'),
('2024002', 'WEB001', 'B'),
('2024003', 'PROG002', 'B'),
('2024003', 'ALG001', 'C'),
('2024004', 'BD001', 'D'),
('2024004', 'WEB001', 'E'),
('2024005', 'ALG001', 'F'),
('2024005', 'SO001', 'D'),
('2024006', 'SO001', 'G'),
('2024006', 'RED001', 'E'),
('2024007', 'IA001', 'F'),
('2024007', 'SEG001', 'G'),
('2024008', 'PROG001', 'A'),
('2024008', 'BD001', 'A'),
('2024009', 'WEB001', 'B'),
('2024009', 'ALG001', 'C'),
('2024010', 'SO001', 'D'),
('2024010', 'RED001', 'E');
