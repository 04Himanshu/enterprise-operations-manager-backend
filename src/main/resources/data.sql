INSERT INTO users (name, username, password, address, phone,created_at,updated_at)
VALUES ('admin', 'admin@gmail.com', '$2a$12$UuxrY4xIqy2Wx1WI1KFuQ.CyXSm/8KKBLmmguh.xKxTmzJecp3EKq', 'GKP', '9999999999',NOW(),NOW());

INSERT INTO user_roles (user_id,roles)
VALUES (1,'ADMIN');

INSERT INTO user_roles (user_id,roles)
VALUES (1,'STAFF');

INSERT INTO user_roles (user_id,roles)
VALUES (1,'USER');


--INSERT INTO users (name, username, password, address, phone,created_at,updated_at)
--VALUES ('user', 'user@gmail.com', '$2a$12$UuxrY4xIqy2Wx1WI1KFuQ.CyXSm/8KKBLmmguh.xKxTmzJecp3EKq', 'DELHI', '9999999999',NOW(),NOW());
--INSERT INTO user_roles (user_id,roles)
--VALUES (2,'USER');