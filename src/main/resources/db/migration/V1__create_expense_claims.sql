CREATE TABLE expense_claims (

    id BIGINT NOT NULL AUTO_INCREMENT,

    employee_id VARCHAR(100) NOT NULL,

    amount DECIMAL(12,2) NOT NULL,

    description VARCHAR(500) NOT NULL,

    status VARCHAR(20) NOT NULL,

    created_at DATETIME(6) NOT NULL,

    PRIMARY KEY (id)

);