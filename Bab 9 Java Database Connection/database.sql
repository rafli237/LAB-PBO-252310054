-- buat database pbo_db terlebih dahulu, lalu jalankan script ini
CREATE TABLE IF NOT EXISTS students (
    id SERIAL PRIMARY KEY,
    npm VARCHAR(20) NOT NULL,
    fullname VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    gender VARCHAR(10) NOT NULL,
    citizenship VARCHAR(50) NOT NULL
);

INSERT INTO students (npm, fullname, email, phone, gender, citizenship)
VALUES ('123456', 'Asisten Dosen PBO', 'asdos.pbo@ibik.ac.id', '081200000000', 'Male', 'Indonesia')
ON CONFLICT (email) DO NOTHING;

CREATE TABLE IF NOT EXISTS student_score (
    id SERIAL PRIMARY KEY,
    npm VARCHAR(20) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    nilai CHAR(1) NOT NULL CHECK (nilai IN ('A','B','C','D','E','F'))
);