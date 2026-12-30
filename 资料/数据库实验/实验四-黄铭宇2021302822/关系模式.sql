
CREATE TABLE Author
(
    AuthorName VARCHAR(20),
    Author_id NUMERIC NOT NULL UNIQUE,
    PRIMARY KEY (Author_id)
);

CREATE TABLE Customer
(
    Customer_id NUMERIC NOT NULL UNIQUE, 
    FirstName VARCHAR(20),
    MiddleName VARCHAR(20),
    LastName VARCHAR(20), 
    MailingAddress VARCHAR(20),
    CreditNumberandExpirationDate VARCHAR(20),
    PhoneNumber	VARCHAR(20), 
    EmailAddress VARCHAR(30),
    PRIMARY KEY (Customer_id)
);

CREATE TABLE Shipment
(
    DateOfShipment DATE, 
    TrackingNumber VARCHAR(20) NOT NULL UNIQUE, 
    DateOfExpectedDelivery DATE,
    PRIMARY KEY(TrackingNumber)
);

CREATE TABLE Promotion
(
    Promotion_id NUMERIC NOT NULL UNIQUE, 
    PercentageDiscountPoints FLOAT, 
    StartDate DATE, 
    EndDate DATE,
    PRIMARY KEY (Promotion_id)
);

CREATE TABLE Publisher
(
    Publisher_id NUMERIC NOT NULL UNIQUE, 
    PublisherName VARCHAR(20) NOT NULL, 
    Address VARCHAR(30),
    PRIMARY KEY (Publisher_id)
);

CREATE TABLE BOOK
(
    Title VARCHAR(30) NOT NULL,
    ISBN  VARCHAR(30) NOT NULL UNIQUE,
    Edition VARCHAR(10),
    DateOfPublication DATE,
    Price VARCHAR(10),
    Description VARCHAR(200),
    Publisher_id INT NOT NULL,
    PRIMARY KEY (ISBN),
    FOREIGN KEY (Publisher_id) REFERENCES Publisher(Publisher_id)
);


CREATE TABLE OrderBook
(
    OrderNumber NUMERIC NOT NULL UNIQUE,
    MailingAddress VARCHAR(30),
    MethodOfShipment VARCHAR(30),
    DateAndTimeOfOrder DATE,
    TotalPriceOfTheOrder FLOAT,
    Customer_id NUMERIC NOT NULL,
    PRIMARY KEY (OrderNumber),
    FOREIGN KEY (Customer_id) REFERENCES Customer(Customer_id)
);

CREATE TABLE Category
(
   CategoryID NUMERIC NOT NULL UNIQUE,
   CategoryName VARCHAR (20) NOT NULL,
   ParentCategoryID NUMERIC,
   PRIMARY KEY (CategoryID),
   FOREIGN KEY (ParentCategoryID) REFERENCES Category(CategoryID)
);

CREATE TABLE LineItem
(   
    OrderNumber NUMERIC, 
    ISBN VARCHAR(30), 
    TrackingNumber VARCHAR(20), 
    Quantity NUMERIC, 
    TotalPrice FLOAT,
    PRIMARY KEY (ISBN,OrderNumber),
    FOREIGN KEY (ISBN) REFERENCES Book(ISBN),
    FOREIGN KEY (OrderNumber) REFERENCES OrderBook(OrderNumber),
    FOREIGN KEY (TrackingNumber) REFERENCES Shipment(TrackingNumber)
);

CREATE TABLE BookAuthor
 (
    ISBN VARCHAR(30), 
    Author_id NUMERIC ,
    PRIMARY KEY (ISBN,Author_id),
	FOREIGN KEY (ISBN) REFERENCES Book(ISBN),
	FOREIGN KEY (Author_id) REFERENCES Author(Author_id)
);

CREATE TABLE BookPromotion
(
    ISBN VARCHAR(30), 
    Promotion_id NUMERIC,
    PRIMARY KEY (ISBN,Promotion_id),
	FOREIGN KEY (ISBN) REFERENCES Book(ISBN),
	FOREIGN KEY (Promotion_id) REFERENCES Promotion(Promotion_id)
);

CREATE TABLE BookCategory
(
	ISBN VARCHAR(30),
	CategoryId NUMERIC NOT NULL,
	PRIMARY KEY (ISBN,CategoryId),
	FOREIGN KEY (ISBN) REFERENCES Book(ISBN),
	FOREIGN KEY (CategoryId) REFERENCES Category(CategoryId)
);

CREATE TABLE Duration
( 
	Promotion_id NUMERIC,
  	StartDate Date,
  	EndDate Date,
  	PRIMARY KEY (Promotion_id,StartDate,EndDate),
  	FOREIGN KEY (Promotion_id) REFERENCES Promotion (Promotion_id)
);
