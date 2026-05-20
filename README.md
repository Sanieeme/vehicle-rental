📁 Project Structure
vehicle-rental/
├── pom.xml
└── src/
├── main/
│   └── java/
│       └── com/
│           └── vehiclerental/
│               ├── Main.java
│               ├── model/
│               │   ├── Vehicle.java
│               │   ├── Customer.java
│               │   ├── Rental.java
│               │   └── RentalStatus.java
│               └── service/
│                   ├── RentalService.java
│                   ├── CarRentalService.java
│                   └── BikeRentalService.java
└── test/
└── java/
└── com/
└── vehiclerental/
├── VehicleTest.java
├── CustomerTest.java
├── RentalTest.java
└── RentalServiceTest.java


⚙️ Implementation Steps

Step 1 — Implement Vehicle

File
model/Vehicle.java

The Vehicle class represents a rental vehicle.

Fields
Field	Type	Details
registrationNumber	String	Unique vehicle ID. Must be private.
brand	String	Vehicle brand. Must be private.
available	boolean	Availability status. Defaults to true. Must be private.
Constructor

Accepts:

String registrationNumber
String brand

Sets availability to true.

Methods
Method	Details
registrationNumber()	Returns registration number
brand()	Returns vehicle brand
isAvailable()	Returns availability
rentOut()	Sets available to false
returnVehicle()	Sets available to true
toString()	Returns readable summary
Step 2 — Implement Customer
File
model/Customer.java

Represents a customer renting vehicles.

Fields
Field	Type
customerId	int
name	String
rentedVehicles	List<Vehicle>

All fields must be private.

Constructor

Accepts:

int customerId
String name

Initialises rentedVehicles as an empty ArrayList.

Methods
Method	Details
customerId()	Returns customer ID
name()	Returns customer name
rentedVehicles()	Returns defensive copy
rentVehicle(Vehicle)	Adds vehicle
returnVehicle(Vehicle)	Removes vehicle
toString()	Returns readable summary
Step 3 — Implement Rental
File
model/Rental.java

Represents a vehicle rental transaction.

Fields
Field	Type
rentalId	int
customer	Customer
vehicle	Vehicle
status	RentalStatus
RentalStatus Enum
PENDING
ACTIVE
COMPLETED
Constructor

Accepts:

int rentalId
Customer customer
Vehicle vehicle

Sets status to PENDING.

Methods
Method	Details
rentalId()	Returns rental ID
customer()	Returns customer
vehicle()	Returns vehicle
status()	Returns status
updateStatus(RentalStatus)	Updates rental status
toString()	Returns readable summary
Step 4 — Implement RentalService (Abstract Class)
File
service/RentalService.java

This abstract class manages vehicles and rentals.

Fields
Field	Type
serviceName	String
vehicles	Map<String, Vehicle>
rentals	List<Rental>
rentalCounter	int

All fields must be private.

Constructor

Accepts:

String serviceName

Initialises collections.

Concrete Methods
Method	Details
addVehicle(Vehicle)	Adds vehicle
getVehicle(String)	Returns vehicle or null
getAllVehicles()	Returns unmodifiable map
createRental(Customer, String)	Creates rental
processNextRental()	Processes first pending rental
rentals()	Returns unmodifiable list
serviceName()	Returns service name
Rental Rules

createRental() should:

Throw IllegalArgumentException if:
vehicle does not exist
vehicle already rented
Increment rentalCounter before assigning ID
Processing Logic

processNextRental():

Finds first PENDING rental
Sets status to ACTIVE

Calls:

prepareVehicle(Rental rental)
Marks vehicle unavailable
Adds vehicle to customer rented list
Returns processed rental

Returns null if no pending rentals exist.

Abstract Method
protected abstract void prepareVehicle(Rental rental);
Step 5 — Implement CarRentalService & BikeRentalService
CarRentalService
File
service/CarRentalService.java

Extends RentalService.

Constructor

Accepts serviceName and passes to super.

prepareVehicle()

Prints:

[serviceName] prepared car for [customerName]
BikeRentalService
File
service/BikeRentalService.java

Extends RentalService.

Constructor

Accepts serviceName and passes to super.

prepareVehicle()

Prints:

[serviceName] prepared bike for [customerName]