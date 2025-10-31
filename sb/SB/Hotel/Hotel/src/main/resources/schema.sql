-- 创建操作日志表
CREATE TABLE IF NOT EXISTS operation_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_no VARCHAR(50) NOT NULL,
    user_name VARCHAR(100) NOT NULL,
    operation VARCHAR(200) NOT NULL,
    details TEXT,
    operation_time DATETIME NOT NULL,
    ip_address VARCHAR(50),
    modified_object VARCHAR(100),
    modified_field VARCHAR(100),
    old_value TEXT,
    new_value TEXT
); 