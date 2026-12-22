-- 1. 创建 Nacos 外置数据库
CREATE DATABASE IF NOT EXISTS `baxian_nacos_dev`
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

-- 2. 创建八仙脚手架业务数据库
CREATE DATABASE IF NOT EXISTS `baxian_dev`
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

-- 3. 创建开发用户
CREATE USER 'baxiandev'@'%'
IDENTIFIED BY 'baxian@123';

-- 4. 授予复制相关权限
GRANT REPLICATION SLAVE, REPLICATION CLIENT
ON *.* TO 'baxiandev'@'%';

-- 5. 授予 Nacos 数据库权限
GRANT ALL PRIVILEGES
ON baxian_nacos_dev.*
TO 'baxiandev'@'%';

-- 6. 授予业务数据库权限
GRANT ALL PRIVILEGES
ON baxian_dev.*
TO 'baxiandev'@'%';

-- 7. 刷新权限
FLUSH PRIVILEGES;