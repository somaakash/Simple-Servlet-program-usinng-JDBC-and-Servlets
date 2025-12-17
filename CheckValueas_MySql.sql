create database creden_tials;

use creden_tials;


CREATE TABLE userdetails (
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO userdetails (username, password) VALUES ('admin', '12345');
INSERT INTO userdetails (username, password) VALUES ('soma', 'pass123');
use creden_tials;
select*from userdetails;
