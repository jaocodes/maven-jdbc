CREATE TABLE IF NOT EXISTS public.people (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INTEGER NOT NULL
);

INSERT INTO public.people (name, age)
VALUES ('Jaocodes Cross', 28);


INSERT INTO public.people (name, age)
VALUES ('Joana', 18);