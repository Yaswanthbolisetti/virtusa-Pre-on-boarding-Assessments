use libdb;

create table Books(bookId int PRIMARY KEY, bookName varchar(30) not null,author varchar(30),category varchar(30),availableCopies int);

create table Students(studId int Primary key,studName varchar(30) not null,email varchar(20),dept varchar(20),joinDate date);

create table IssuedBooks(studId int,
						bookId int,
						issueId int primary key,
                        issueDate date,
                        returnDate date default null,
                        
                        foreign key(studId) references Students(studId),
						foreign key(bookId) references Books(bookId)
);

insert into Books(bookId,bookName,author,category,availableCopies) values (101, 'DataStructures and Algorithms', 'Mark Allen Weiss', 'programming', 5),
(102, 'Harry Potter', 'J.K. Rowling', 'Fiction', 3),
(103, 'Indian History', 'Bipin Chandra', 'History', 4),
(104, 'Operating Systems', 'Galvin', 'programming', 2),
(105, 'Wings of Fire', 'A.P.J Abdul Kalam', 'Biography', 6);


insert into Students(studId,studName,email,dept,joinDate) values (201,'raj','raj20@gmail.com','cse','2022-06-30'),
(202,'rahul','rahul5@gmail.com','ece','2021-06-15'),
(203, 'Sneha', 'sneha@gmail.com','ece','2020-09-20'),
(204, 'Meena', 'meena@gmail.com', 'eee','2023-02-05'),
(205, 'Kiran', 'kiran@gmail.com', 'eee','2019-11-11');

INSERT INTO IssuedBooks (studId, bookId, issueId, issueDate, returnDate) VALUES
(201, 101, 1, '2026-03-08', NULL),
(202, 102, 2, '2026-03-18', '2026-03-22'),
(202, 105, 3, '2026-03-18', '2026-03-22'),
(203, 103, 4, '2026-04-02', NULL),
(204, 104, 5, '2026-03-01', NULL),
(205, 105, 6, '2026-03-05', '2026-03-25');

select *
from Students s
join IssuedBooks i
on s.studId = i.studId
where datediff(Current_date,i.issueDate) > 14 and i.returnDate is null;

-- where i.issueDate < date_sub(current_date,interval 14 day);

select b.category,count(*)
from IssuedBooks i
join Books b
on i.bookId = b.bookId
group by b.category
order by count(*) desc,b.category asc;

SET SQL_SAFE_UPDATES = 0;

SET FOREIGN_KEY_CHECKS = 0;


delete 
from Students 
where studId not in (
	select studId from issuedBooks where issueDate >= date_sub(current_date,interval 3 year)
)
and joinDate < date_sub(current_date,interval 3 year);


SET FOREIGN_KEY_CHECKS = 1;

select date_sub(current_date,interval 1 month);







