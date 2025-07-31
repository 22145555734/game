create table users
(
    id          int auto_increment
        primary key,
    name        varchar(50) not null,
    student_id  varchar(8)  not null,
    update_time datetime    null,
    forntend    int         not null,
    backend     int         not null,
    product     int         not null,
    security    int         not null,
    algorithm   int         not null,
    iot         int         not null,
    game        int         not null
);

INSERT INTO game.users (id, name, student_id, update_time, forntend, backend, product, security, algorithm, iot, game) VALUES (1, '张三', '20230001', '2023-09-01 08:30:00', 0, 1, 0, 1, 0, 1, 0);
INSERT INTO game.users (id, name, student_id, update_time, forntend, backend, product, security, algorithm, iot, game) VALUES (2, '李四', '20230002', '2023-09-01 09:15:00', 1, 1, 1, 0, 1, 1, 1);
INSERT INTO game.users (id, name, student_id, update_time, forntend, backend, product, security, algorithm, iot, game) VALUES (3, '王五', '20230003', null, 0, 1, 1, 0, 1, 1, 0);