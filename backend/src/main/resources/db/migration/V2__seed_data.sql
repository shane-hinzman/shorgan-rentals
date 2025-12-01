-- Insert default admin user (password: Admin123!)
-- Password hash is BCrypt for "Admin123!"
INSERT INTO users (id, email, password_hash, first_name, last_name, phone_number, role, is_active, is_email_verified)
VALUES (
    uuid_generate_v4(),
    'admin@shorgan.com',
    '$2a$10$rYqKvKZQqJXqVQJQrQqKZ.QqKZQqJXqVQJQrQqKZ.QqKZQqJXqVQJ',
    'Admin',
    'User',
    '+1234567890',
    'ROLE_ADMIN',
    true,
    true
);

-- Insert default application form
INSERT INTO application_forms (id, name, description, is_active, is_default, created_by)
VALUES (
    uuid_generate_v4(),
    'Standard Rental Application',
    'Default application form for all properties',
    true,
    true,
    (SELECT id FROM users WHERE email = 'admin@shorgan.com')
);

-- Insert default application form questions
INSERT INTO form_questions (form_id, question_text, question_type, is_required, display_order)
VALUES
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current Address', 'TEXT', true, 1),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current City', 'TEXT', true, 2),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current State', 'TEXT', true, 3),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current ZIP Code', 'TEXT', true, 4),
    ((SELECT id FROM application_forms WHERE is_default = true), 'How long have you lived at your current address?', 'TEXT', true, 5),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current monthly rent/mortgage', 'NUMBER', true, 6),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Reason for moving', 'TEXTAREA', true, 7),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Current Employer', 'TEXT', true, 8),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Job Title', 'TEXT', true, 9),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Length of Employment', 'TEXT', true, 10),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Annual Income', 'NUMBER', true, 11),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Emergency Contact Name', 'TEXT', true, 12),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Emergency Contact Phone', 'TEXT', true, 13),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Emergency Contact Relationship', 'TEXT', true, 14),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Do you have pets?', 'BOOLEAN', true, 15),
    ((SELECT id FROM application_forms WHERE is_default = true), 'If yes, please describe your pets', 'TEXTAREA', false, 16),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Do you smoke?', 'BOOLEAN', true, 17),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Number of occupants', 'NUMBER', true, 18),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Have you ever been evicted?', 'BOOLEAN', true, 19),
    ((SELECT id FROM application_forms WHERE is_default = true), 'If yes, please explain', 'TEXTAREA', false, 20),
    ((SELECT id FROM application_forms WHERE is_default = true), 'References (Previous Landlord)', 'TEXTAREA', true, 21),
    ((SELECT id FROM application_forms WHERE is_default = true), 'Additional Information', 'TEXTAREA', false, 22);
