USE book_manager;

    INSERT INTO book
    VALUES (100, 'Kotlin入門', 'コトリン太郎', '1950-10-1'),
           (200, 'Java入門', 'ジャヴァ太郎', '2005-08-29');

    INSERT INTO user
    VALUES (1, 'admin@test.com', '$argon2id$v=19$m=19456,t=2,p=1$SXNLUmJ4THJTR3JWVko3Rg$l53v24JWN6k1gOCleo+wX4ysF7It5BQKz88UwLRu2xE
', '管理者', 'ADMIN'),
           (2, 'user@test.com', '$argon2id$v=19$m=19456,t=2,p=1$L29JNSt4dTg1Mm13cEZhWA$k7+W5XJ2dcqhCvzClpRGHflW+mUPAXGwvPq/Z5RFZng
', 'ユーザー', 'USER');