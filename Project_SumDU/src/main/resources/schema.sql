CREATE TABLE IF NOT EXISTS books(
                      id bigint GENERATED ALWAYS AS IDENTITY PRIMARY key,
                      bookType varchar(25) not null,
                      title varchar(60) not null,
                      author varchar(60) not null,
                      publication_year int not null,
                      price numeric(24, 2) not null,
                      duration smallint,
                      reader varchar(60),
                      illustrator varchar(60),
                      link varchar(100),
                      num_of_pages smallint
);

ALTER TABLE books
ADD COLUMN IF NOT EXISTS UUID UUID
DEFAULT gen_random_uuid() NOT NULL UNIQUE;

