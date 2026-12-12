CREATE table room(
id int auto_increment primary key,
hire_fullname varchar(50) not null ,
mobile varchar(10) not null,
start_date date not null ,
payment_id int not null,
note nvarchar(200)
);

create table payment_method(
id int auto_increment primary key,
payment_name varchar(256),
note nvarchar(2000)
);

ALTER TABLE room
ADD CONSTRAINT fk_room_payment_method
FOREIGN KEY (payment_id)
REFERENCES payment_method(id);