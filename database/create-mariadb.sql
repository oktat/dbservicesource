
create database emps;

use emps;

create table employees (
  id int not null primary key auto_increment,
  name varchar(255),
  city varchar(255),
  salary decimal
);

grant all privileges 
on emps.* 
to 'emps'@'%'
identified by 'titok';

flush privileges;
