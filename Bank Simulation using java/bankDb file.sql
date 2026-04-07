create database bankdb;
use bankdb;

create table Accounts(accountNumber int auto_increment primary key,name varchar(50),accType varchar(15),balance double);

ALTER TABLE accounts AUTO_INCREMENT = 1000;

create table transactions(transactionId int auto_increment primary key,
accountNumber int,
transactiontype varchar(20),
amount double,
dateandtime timestamp default current_timestamp,
foreign key(accountNumber) references Accounts(accountNumber)
);

alter table transactions add column balance double;

drop table transactions;
drop table Accounts;

truncate table Accounts;
truncate table transactions;

delete from transactions where transactionId = 4;
update Accounts set balance = 10000 where accountNumber = 1000;
alter table transactions modify column transactiontype varchar(100);

