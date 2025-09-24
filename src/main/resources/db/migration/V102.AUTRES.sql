CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    deleted_at TIMESTAMP NULL
);

CREATE TABLE role_permissions (
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_rp_role FOREIGN KEY (role_id) REFERENCES roles(id),
    CONSTRAINT fk_rp_permission FOREIGN KEY (permission_id) REFERENCES permissions(id)
);


CREATE TABLE person_permissions (
    person_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (person_id, permission_id),
    CONSTRAINT fk_pp_person FOREIGN KEY (person_id) REFERENCES persons(id),
    CONSTRAINT fk_pp_permission FOREIGN KEY (permission_id) REFERENCES permissions(id)
);