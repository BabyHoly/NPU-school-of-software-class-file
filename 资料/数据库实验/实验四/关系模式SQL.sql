/*第一步执行

*/

create table Book
(BookTitle char(20),
 BookISBN char(20) primary key,
 BookEdition int,
 DateOfPublication date,
 BookPrice real,
 BookDescription char(50)
);

create table Author
(AuthorName char(20),
 AuthorId char(20) primary key
);

create table Publisher
(PublisherId int primary key,
 PublisherName char(20),
 PublisherAddress char(50),
 unique(PublisherName,PublisherAddress)
);

create table Customer
(CustomerId char(20) primary key,
 CustomerFirstName char(20),
 CustomerMiddleName char(20),
 CustomerLastName char(20),
 MailingAddress char(50),
 CustomerCreditCardNumberAndExpirationDate char(50) unique,
 CustomerPhoneNumber char(20),
 CustomerEmailAdress char(20)
);

create table Shipment
(DateOfShipment date,
 TrackingNumber char(20) primary key,
 DateOfExpectedDelivery date
);

create table "order"
(OrderNumber int primary key,
 MailingAdress char(50),
 MethodOfShipment char(10),
 DateOfOrder date,
 TimeOfOrder time
);

create table Promotion
(PromotionId int primary key,
 PercentageDiscountPoint real,
 StartDate date,
 EndDate date
);

create table Category
(CategoryId int primary key,
 CategoryName char(30)
);

/*第二部执行
本题中没有1对1的弱实体，跳过*/

/*第三部执行
弱实体 1对多的关联关系，在多方引入1方主键作为外键，主键为自己的部分属性和外键的组合
*/
create table LineItem
(PriceOfEachBook double precision,
 QuantityOfEachItemOrderd int,
 Ordernumber int,
 BookISBN char(20),
 TrackingNumber char(20),
 foreign key(TrackingNumber) references Shipment(TrackingNumber),
 foreign key(BookISBN) references Book(BookISBN),
 foreign key(OrderNumber) references "Order"(OrderNumber),
 primary key(PriceOfEachBook,QuantityOfEachItemOrderd,Ordernumber,BookISBN,TrackingNumber)
);
/*多对多没有本题中没有*/
/*第四步跳过*/

/*第五步*/
alter table publisher 
add BookISBN char(20),
add foreign key (BookISBN) references Book(BookISBN);

alter table customer
add OrderNUmber int,
add foreign key (OrderNumber) references "`Order`"(OrderNumber);

/*第六步*/
create table Book_Author
(BookISBN char(20),
 AuthorId char(20),
 foreign key (BookISBN) references Book(BookISBN),
 foreign key (AuthorId) references Author(AuthorId),
 primary key (BookISBN,AuthorId)
);

create table Book_Category
(BookISBN char(20),
 CategoryId int,
 foreign key (BookISBN) references Book(BookISBN),
 foreign key (CateGoryId) references Category(CategoryId),
 primary key (BookISBN,CategoryId)
);

create table Book_Promotion
(BookISBN char(20),
 PromotionId int,
 foreign key (BookISBN) references Book(BookISBN),
 foreign key (PromotionId) references Promotion(PromotionId),
 primary key (BookISBN,PromotionId)
);

/*第七步*/
create table Order_price
(OrderNumber int,
 price double precision,
 foreign key (OrderNumber) references "`Order`"(OrderNumber),
 primary key (OrderNumber,Price)
);

/*第八步跳过*/

/*第九步*/
create table categorykid
(Categoryid int primary key,
 CategoryName char(20),
 CategoryParentId int,
 foreign key (categoryParentId) references Category(CategoryId)
);