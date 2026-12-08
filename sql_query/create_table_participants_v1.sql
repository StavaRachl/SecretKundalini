CREATE TABLE participants
(
    chat_id            BIGINT PRIMARY KEY   NOT NULL,
    username           VARCHAR(255)         NOT NULL,
    recipient_id       BIGINT,
    recipient_username VARCHAR(255),
    free               BOOLEAN DEFAULT TRUE
);