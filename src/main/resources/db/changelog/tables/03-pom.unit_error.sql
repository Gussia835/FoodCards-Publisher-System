-- 03-pom.unit_error.sql
--liquibase formatted sql
--changeset DmitriyFedotov:04-create-unit-error-table

CREATE TABLE IF NOT EXISTS itone_user.unit_error (
    id BIGINT DEFAULT nextval('POM_UNIT_ERROR_SEQ') PRIMARY KEY,
    unit_id BIGINT,
    error_seq SMALLINT,
    error_code VARCHAR(3),
    error_field VARCHAR(2000),
    error_msg VARCHAR(1000),
    file_id BIGINT,
    CONSTRAINT fk_unit_error_file FOREIGN KEY (file_id) REFERENCES itone_user.file (id) ON DELETE CASCADE,
    CONSTRAINT fk_unit_error_unit FOREIGN KEY (unit_id) REFERENCES itone_user.unit (id) ON DELETE SET NULL
);