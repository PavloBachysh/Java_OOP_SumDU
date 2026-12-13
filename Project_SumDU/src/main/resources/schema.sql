CREATE TABLE IF NOT EXISTS books(
                      id bigint GENERATED ALWAYS AS IDENTITY PRIMARY key,
                      bookType varchar(25) not null,
                      title varchar(50) not null,
                      author varchar(50) not null,
                      publication_year int not null,
                      price numeric(12, 2) not null,
                      duration smallint,
                      reader varchar(50),
                      illustrator varchar(50),
                      link varchar(100),
                      num_of_pages smallint
);

