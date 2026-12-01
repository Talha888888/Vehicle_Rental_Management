# Vehicle Rental Management System

**Course:** BIC1224 – Object-Oriented Programming  
**Language:** Java 17 or later  
**Application:** Java Swing desktop application  
**Persistence:** Java object serialization (`rental_data.dat`)

## Included in this package

- Runnable application: `VehicleRentalManagementSystem.jar`
- Complete Java source code: `src/main/java/`
- Repeatable logic tests: `src/test/java/`
- Windows and macOS/Linux launch/build/test scripts
- `TEST_RESULTS.txt`: output from the logic test suite run during packaging

## Implemented functions

- Add Car, Motorcycle and Van records; reject duplicate registration numbers.
- Register customers; reject duplicate customer IDs.
- View all vehicles and available vehicles.
- Search vehicles by registration number and customers by ID.
- Rent an available vehicle to a registered customer.
- Return a vehicle, calculate late fees and record payment method (Cash, Card or Mobile Banking).
- View rental history and a customer's rentals.
- Generate revenue report by vehicle type.
- Save and load all records using one object stream, preserving shared object references.
- Validate user input and display errors through Swing dialogs.

## Business rules

| Vehicle | Rental charge | Late fee per late day |
|---|---|---|
| Car | Daily rate × agreed days | 1.5 × daily rate |
| Motorcycle | Daily rate × days; 5% discount when days > 5 | 1.5 × daily rate |
| Van | Daily rate × days + 10% service charge | 2.0 × daily rate |

Late days = `max(0, actual days used - agreed days)`. Payment is recorded locally; no external payment is processed.

## Run on Windows

1. Install JDK 17 or later.
2. Extract the ZIP file.
3. Double-click `run.bat`, or double-click `VehicleRentalManagementSystem.jar` if Java is configured for JAR files.
4. Use **Save Data** before closing. The file `rental_data.dat` is created in the working folder.

## Run on macOS/Linux

1. Install JDK 17 or later.
2. Extract the ZIP file.
3. In a terminal, open the extracted folder and run `./run.sh`.
4. Use **Save Data** before closing.

## Build from source

- Windows: run `build.bat`
- macOS/Linux: run `./build.sh`

## Run logic tests

- Windows: run `test.bat`
- macOS/Linux: run `./test.sh`

The logic test suite contains 20 repeatable checks. It does not replace manual GUI testing of each button and dialog on the team's computer. Capture genuine screenshots and record manual GUI test outcomes before using them as report evidence.

## Project structure

```text
VehicleRentalProject/
├── VehicleRentalManagementSystem.jar
├── src/
│   ├── main/java/vehiclerental/   # application source
│   └── test/java/vehiclerental/   # repeatable logic checks
├── out/                           # compiled classes
├── README.md
├── TEST_RESULTS.txt
├── run.bat / run.sh
├── build.bat / build.sh
└── test.bat / test.sh
```

## Scope and limitations

This is a local, single-user educational system. Payment is recorded as a transaction record only; there is no bank or payment-gateway integration. The return workflow uses the actual number of days entered by the staff member. The logic test suite is not a substitute for manual GUI verification.

## Open in IntelliJ IDEA (Maven project)

1. Extract the ZIP archive first; do not open the ZIP itself.
2. In IntelliJ IDEA choose **File → Open**.
3. Select the `VehicleRentalProject` folder that contains `pom.xml`, or select `pom.xml` directly.
4. If prompted, choose **Open as Project** and **Load Maven Project**.
5. Set Project SDK to JDK 17 or later under **File → Project Structure → Project**.
6. Open `src/main/java/vehiclerental/MainFrame.java` and click the green run icon beside `main`.

You can also open the Maven tool window and run `Plugins → exec → exec:java`.
