-- Create Pathology Database and Tables

-- Pathology Test
CREATE TABLE pathology_test (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    test_name VARCHAR(100) NOT NULL,
    test_code VARCHAR(50) NOT NULL UNIQUE,
    sample_type VARCHAR(50) NOT NULL,
    normal_range VARCHAR(100),
    price DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- Test Order (Lab Request)
CREATE TABLE test_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    patient_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    order_date DATE NOT NULL,
    test_id BIGINT NOT NULL,
    status ENUM('PENDING', 'COMPLETED') DEFAULT 'PENDING',

    CONSTRAINT fk_test_order_test
        FOREIGN KEY (test_id)
        REFERENCES pathology_test(id)
);



-- Test Result
CREATE TABLE test_result (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL UNIQUE,
    result_value VARCHAR(100) NOT NULL,
    technician_notes VARCHAR(255),
    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_result_order
        FOREIGN KEY (order_id)
        REFERENCES test_order(id)
);