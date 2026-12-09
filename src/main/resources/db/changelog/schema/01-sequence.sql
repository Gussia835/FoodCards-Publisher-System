--liquibase formatted sql
--changeset liquibase:create-schema-itone-user

CREATE SCHEMA IF NOT EXISTS itone_user;

CREATE SEQUENCE IF NOT EXISTS itone_user.pom_file_seq
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    NO MAXVALUE;


CREATE SEQUENCE IF NOT EXISTS itone_user.POM_UNIT_SEQ
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    NO MAXVALUE;


CREATE SEQUENCE IF NOT EXISTS itone_user.POM_UNIT_ERROR_SEQ
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    NO MAXVALUE;


