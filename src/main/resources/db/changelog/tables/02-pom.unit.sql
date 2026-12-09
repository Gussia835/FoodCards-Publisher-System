-- 02-pom.unit.sql
--liquibase formatted sql
--changeset DmitriyFedotov:03-create-unit-table

CREATE TABLE IF NOT EXISTS itone_user.unit (
    id BIGINT DEFAULT nextval('POM_UNIT_SEQ') PRIMARY KEY,
    file_id BIGINT,
    ins_time TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP NOT NULL,
    pom_type VARCHAR(3),
    status VARCHAR(10),
    unit_value VARCHAR(2000),
    upd_time TIMESTAMPTZ,
    add_value VARCHAR(100),
    CONSTRAINT fk_unit_file FOREIGN KEY (file_id) REFERENCES itone_user.file (id) ON DELETE CASCADE
);