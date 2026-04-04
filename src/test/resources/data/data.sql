SELECT setval('warehouse.user_id_seq', 1, false);

create table if not exists warehouse.users(
id bigint default nextval('warehouse.user_id_seq'::regclass) not null constraint users_pkey primary key,
login varchar(255) not null constraint users_login_key unique,
email varchar(255) not null
);

INSERT INTO warehouse.users (login, email) VALUES
('ivanov_pro', 'ivanov.pro@example.com'),
('petrova_marya', 'marya.petrova@mail.ru'),
('sidorov_max', 'max.sidorov@yandex.ru'),
('kuznetsova_anna', 'anna.kuznetsova@gmail.com'),
('smirnov_dmitry', 'dmitry.smirnov@domain.com');
