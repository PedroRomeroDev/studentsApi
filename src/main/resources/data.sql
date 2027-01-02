CREATE TABLE COURSE (
    id             VARCHAR(255) NOT NULL PRIMARY KEY,
    nome           VARCHAR(100) NOT NULL,
    carga_horaria  NUMERIC(5)   NOT NULL
);

CREATE TABLE STUDENT (
    id         VARCHAR(255) NOT NULL PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    cpf        VARCHAR(11)  NOT NULL,
    idade      NUMERIC(2),
    course_id  VARCHAR(255) NOT NULL,
    CONSTRAINT fk_student_course
        FOREIGN KEY (course_id) REFERENCES COURSE (id)
);