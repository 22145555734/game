create table users
(
    id          int auto_increment
        primary key,
    name        varchar(50) not null,
    student_id  varchar(8)  not null,
    update_time datetime    null,
    frontend    int         not null,
    backend     int         not null,
    product     int         not null,
    security    int         not null,
    algorithm   int         not null,
    iot         int         not null,
    game        int         not null
);