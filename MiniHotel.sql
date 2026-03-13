Create Database MiniHotel;

-- Role To detifine
Create Table Roles
(
	RoleID varchar(200) Primary Key, -- Using UUIDv7
    RoleName varchar(50),
    Description varchar(200)
);

-- Users
Create Table Users
(
	UserID varchar(200) primary key,
    RoleID varchar(200), foreign key (RoleID) references Roles (RoleID),
    Username varchar(50),
    PasswordHash varchar(355),
    PhoneNumber varchar(35),
    IsActive bit default 1,
    CreateAt datetime default current_timestamp
);

-- Profile Users
Create Table UserProfiles
(
	ProfileID varchar(200) primary key, #Using UUIDv7
    UserID varchar(200), foreign key (UserID) references Users (UserID),
    PersonalID varchar(100),
    FirstName varchar(50),
    LastName varchar(50),
    Email varchar(200),
    Address varchar(555)
);

-- Import Status
Create Table ImportStatus
(
	StatusID varchar (200) primary key, #Using UUIDv7
    StatusName varchar(155),
    Description varchar(355)
);


-- Room Types
Create Table RoomTypes
(
	TypeID varchar(200) primary key,
    TypeName varchar(155),
    Beds int,
    Capacity int,
    BasePrice Decimal (18,2),
    Description varchar(255),
    CreateAt datetime default current_timestamp
);

-- Room
Create Table Rooms
(
	RoomID varchar (200) primary key, #Using UUIDv7
    RoomType varchar(200), foreign key (RoomType) references RoomTypes (TypeID),
    RoomName varchar(35),
    Floor varchar(35),
    Status varchar (200), foreign key (Status) references ImportStatus (StatusID),
    CreateAt DateTime default current_timestamp
);

-- Rome Package
Create Table RoomPackages
(
	PackageID varchar(200) primary key, #Using UUIDv7
    PackageName varchar (155),
    Description Text,
    ExtraPrice decimal (18, 2),
    CreateAt datetime default current_timestamp
);

-- Bookings Table
Create Table Bookings
(
	BookingID varchar (200) primary key,
    UserID varchar(200), foreign key (UserID) references Users (UserID),
    CheckIn date,
    CheckOut date,
    Guests int,
    Status varchar (200),
    CreateAt datetime default current_timestamp
);

-- BookingRooms
Create Table BookingRooms
(
	BRoomID varchar(200) primary key,
    BookingID varchar(200), foreign key (BookingID) references Bookings (BookingID),
    RoomID varchar(200), foreign key (RoomID) references Rooms (RoomID),
    PackageID varchar(200), foreign key (PackageID) references RoomPackages (PackageID),
    Quantity int
);

Create Table Services
(
	ServiceID varchar(200) primary key,
    ServiceName varchar(200),
    Price decimal(18,2)
);

-- Booking Service
Create Table BookingService
(
	BServiceID varchar(200) primary key,
    BookingID varchar(200), foreign key (BookingID) references Bookings (BookingID),
    ServiceID varchar(200), foreign key (ServiceID) references Services (ServiceID)
);

-- Cart
Create Table Carts
(
	CartID varchar(200) primary key,
    UserID varchar(200), foreign key (UserID) references Users (UserID),
    CreateAt datetime default current_timestamp
);

Create Table CartItems
(
	CItemID varchar(200) primary key,
    CartID varchar(200), foreign key (CartID) references Carts (CartID),
    RoomID varchar(200), foreign key (RoomID) references Rooms (RoomID),
    PackageID varchar(200), foreign key (PackageID) references RoomPackages (PackageID),
    Quantity int,
    CheckIn datetime,
    CheckOut datetime,
    Guests int
);

##########
#Table to get activity log 
	Create Table ActivityLogs
	(
		LogID varchar(200) primary key, #Using UUIDv7
		UserID varchar(200), Foreign Key (UserID) References Users (UserID),
		Action varchar(500),
		TargetTable varchar(255),
		TargetID varchar(200),
		TargetName varchar(200),
		TimeStamp datetime default current_timestamp
	);
