CREATE  TABLE roles(

id UUID PRIMARY KEY,
name VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO roles(id,name)
VALUES
(gen_random_uuid(),'ROLE_ADMIN'),
(gen_random_uuid(),'ROLE_USER'),
(gen_random_uuid(),'ROLE_AGENT');