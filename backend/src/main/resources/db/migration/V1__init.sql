-- ============================================================================
-- V1__init.sql : Smart Library Navigator initial schema
-- Engine: InnoDB, charset utf8mb4 (MariaDB)
-- ============================================================================

-- ---------------------------------------------------------------------------
-- users
-- ---------------------------------------------------------------------------
CREATE TABLE users (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    full_name     VARCHAR(150) NOT NULL,
    email         VARCHAR(150) NOT NULL,
    username      VARCHAR(100) NOT NULL,
    password      VARCHAR(255) NOT NULL,
    role          VARCHAR(20)  NOT NULL,
    status        VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    student_code  VARCHAR(50)  NULL,
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_users PRIMARY KEY (id),
    CONSTRAINT uq_users_email UNIQUE (email),
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT uq_users_student_code UNIQUE (student_code),
    CONSTRAINT chk_users_role CHECK (role IN ('STUDENT', 'LIBRARIAN', 'ADMIN')),
    CONSTRAINT chk_users_status CHECK (status IN ('ACTIVE', 'LOCKED'))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- authors
-- ---------------------------------------------------------------------------
CREATE TABLE authors (
    id    BIGINT       NOT NULL AUTO_INCREMENT,
    name  VARCHAR(150) NOT NULL,
    CONSTRAINT pk_authors PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- publishers
-- ---------------------------------------------------------------------------
CREATE TABLE publishers (
    id    BIGINT       NOT NULL AUTO_INCREMENT,
    name  VARCHAR(150) NOT NULL,
    CONSTRAINT pk_publishers PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- categories
-- ---------------------------------------------------------------------------
CREATE TABLE categories (
    id    BIGINT       NOT NULL AUTO_INCREMENT,
    name  VARCHAR(150) NOT NULL,
    CONSTRAINT pk_categories PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- book_locations
-- ---------------------------------------------------------------------------
CREATE TABLE book_locations (
    id     BIGINT      NOT NULL AUTO_INCREMENT,
    area   VARCHAR(50) NOT NULL,
    shelf  VARCHAR(50) NOT NULL,
    level  VARCHAR(50) NOT NULL,
    cell   VARCHAR(50) NOT NULL,
    CONSTRAINT pk_book_locations PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- books
-- ---------------------------------------------------------------------------
CREATE TABLE books (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    title               VARCHAR(255) NOT NULL,
    isbn                VARCHAR(20)  NULL,
    cover_image_url     VARCHAR(500) NULL,
    author_id           BIGINT       NULL,
    publisher_id        BIGINT       NULL,
    category_id         BIGINT       NULL,
    description         TEXT         NULL,
    total_quantity      INT          NOT NULL DEFAULT 0,
    available_quantity  INT          NOT NULL DEFAULT 0,
    status              VARCHAR(20)  NOT NULL DEFAULT 'AVAILABLE',
    location_id         BIGINT       NULL,
    created_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_books PRIMARY KEY (id),
    CONSTRAINT uq_books_isbn UNIQUE (isbn),
    CONSTRAINT fk_books_author FOREIGN KEY (author_id) REFERENCES authors (id),
    CONSTRAINT fk_books_publisher FOREIGN KEY (publisher_id) REFERENCES publishers (id),
    CONSTRAINT fk_books_category FOREIGN KEY (category_id) REFERENCES categories (id),
    CONSTRAINT fk_books_location FOREIGN KEY (location_id) REFERENCES book_locations (id),
    CONSTRAINT chk_books_status CHECK (status IN ('AVAILABLE', 'UNAVAILABLE'))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- borrow_requests
-- ---------------------------------------------------------------------------
CREATE TABLE borrow_requests (
    id            BIGINT      NOT NULL AUTO_INCREMENT,
    student_id    BIGINT      NOT NULL,
    book_id       BIGINT      NOT NULL,
    status        VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    requested_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_borrow_requests PRIMARY KEY (id),
    CONSTRAINT fk_borrow_requests_student FOREIGN KEY (student_id) REFERENCES users (id),
    CONSTRAINT fk_borrow_requests_book FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT chk_borrow_requests_status
        CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED', 'CANCELLED'))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- borrow_records
-- ---------------------------------------------------------------------------
CREATE TABLE borrow_records (
    id            BIGINT      NOT NULL AUTO_INCREMENT,
    request_id    BIGINT      NULL,
    student_id    BIGINT      NOT NULL,
    book_id       BIGINT      NOT NULL,
    librarian_id  BIGINT      NULL,
    borrowed_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    due_at        DATETIME    NOT NULL,
    returned_at   DATETIME    NULL,
    status        VARCHAR(20) NOT NULL DEFAULT 'BORROWED',
    renew_count   INT         NOT NULL DEFAULT 0,
    CONSTRAINT pk_borrow_records PRIMARY KEY (id),
    CONSTRAINT fk_borrow_records_request FOREIGN KEY (request_id) REFERENCES borrow_requests (id),
    CONSTRAINT fk_borrow_records_student FOREIGN KEY (student_id) REFERENCES users (id),
    CONSTRAINT fk_borrow_records_book FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT fk_borrow_records_librarian FOREIGN KEY (librarian_id) REFERENCES users (id),
    CONSTRAINT chk_borrow_records_status
        CHECK (status IN ('BORROWED', 'RETURNED', 'OVERDUE'))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ---------------------------------------------------------------------------
-- library_policies
-- ---------------------------------------------------------------------------
CREATE TABLE library_policies (
    id                    BIGINT NOT NULL AUTO_INCREMENT,
    max_borrow_limit      INT    NOT NULL DEFAULT 5,
    borrow_duration_days  INT    NOT NULL DEFAULT 14,
    max_renew             INT    NOT NULL DEFAULT 2,
    CONSTRAINT pk_library_policies PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- ============================================================================
-- Seed data
-- ============================================================================

-- Default library policy
INSERT INTO library_policies (max_borrow_limit, borrow_duration_days, max_renew)
VALUES (5, 14, 2);

-- Default admin account.
-- username: admin
-- password: Admin@123  (BCrypt hash below)
INSERT INTO users (full_name, email, username, password, role, status, student_code)
VALUES (
    'System Administrator',
    'admin@library.local',
    'admin',
    '$2b$10$wLS0MX394Vou.q0cbwv1Yu12LIsJM/XCRt/MGOHEEyabmYamB4CP2',
    'ADMIN',
    'ACTIVE',
    NULL
);
