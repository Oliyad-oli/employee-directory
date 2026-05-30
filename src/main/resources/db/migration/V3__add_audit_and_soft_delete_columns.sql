-- Add audit and soft delete columns to departments table
ALTER TABLE departments
ADD COLUMN updated_at TIMESTAMP,
ADD COLUMN created_by VARCHAR(100),
ADD COLUMN updated_by VARCHAR(100),
ADD COLUMN deleted BOOLEAN NOT NULL DEFAULT FALSE,
ADD COLUMN deleted_at TIMESTAMP,
ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

-- Add audit and soft delete columns to employees table
ALTER TABLE employees
ADD COLUMN updated_at TIMESTAMP,
ADD COLUMN created_by VARCHAR(100),
ADD COLUMN updated_by VARCHAR(100),
ADD COLUMN deleted BOOLEAN NOT NULL DEFAULT FALSE,
ADD COLUMN deleted_at TIMESTAMP,
ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

-- Create index for soft delete queries
CREATE INDEX ix_departments_deleted ON departments(deleted);
CREATE INDEX ix_employees_deleted ON employees(deleted);
