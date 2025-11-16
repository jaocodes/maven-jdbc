CREATE TABLE IF NOT EXISTS public.persons (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INTEGER NOT NULL
);

INSERT INTO public.persons (name, age)
VALUES ('Jaocodes Cross', 28);


INSERT INTO public.persons (name, age)
VALUES ('Joana', 18);