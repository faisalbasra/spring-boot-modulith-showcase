create table bookmarks
(
    id          bigserial primary key,
    title       varchar(255) not null,
    description text,
    created_at  timestamp    not null default now()
);
