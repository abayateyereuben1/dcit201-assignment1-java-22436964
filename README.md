# DCIT 201:Assignment 1
- **Name:** Abayateye Reuben Tetteh
- **Student ID:** 22436964
- **Repository Link:** https://github.com/abayateyereuben1/dcit201-assignment1-java-22436964


## Question 1: Encapsulation (Mobile Money Wallet)
## How to run:
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:
```
Valid deposit (6000): true
Invalid deposit (-100): false
Withdraw wrong PIN: false
Valid withdrawal (1500): true
Transfer 1000 to wallet2: true
Withdraw larger than balance: false
Withdraw over daily limit: false
Change PIN (wrong old PIN): false
Change PIN (valid): true
Withdraw with new PIN (200): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets
ABAYATEYE REUBEN TETTEH (059**626): GHS 3300.00 | Transactions: 4
ABAYATEYE RICHMOND TEYE (053**656): GHS 1000.00 | Transactions: 1
```

### Answer to README Question
** Explaination to why there is no `setBalance()` or `getPin()`:When we leave out setBalance(),it forces all changes regarding money to pass through deposit(),withdraw(),and transfer(), which help check the PIN,balance, and daily limit.
When we leave out getPin(),it keeps the user's PIN hidden inside the class so that outside codes cannot read it.

**What could go wrong if `balance` were public:** Any code fom outside could change the balance directly either setting it to a negative number or a large amount without checking the PIN or following the daily withdrawal limit.



## Question 2

### How to Run
``` bash
cd q2-inheritance
javac *.java
java VehicleTest

```

Output
java VehicleTest
Trotro (ER-1234-22) - Capacity: 18, Base Fare: GHS 5.0, Destination: Nkawkaw - Tafo
Fare for 20 km: GHS 15.0
Taxi (GW-5678-21) - Capacity: 4, Base Fare: GHS 10.0, Airport Drop: true
Fare for 20 km: GHS 55.0
IntercityBus (AS-9012-23) - Capacity: 45, Base Fare: GHS 50.0, Has AC: true
Fare for 20 km: GHS 81.0
VipBus (GE-3456-24) - Capacity: 35, Base Fare: GHS 80.0, Has AC: true, Has WiFi: true
Fare for 20 km: GHS 131.0

Class Hierarchy Diagram

Vehicle
|_Trotro
|_Taxi
|_IntercityBus
     |_VipBus



Answers to README Questions:
**Ovarriding getRegistrationNumber()**:Because we have already pronounced getRegistrationNumber as final im Vehicle, no subclass can override it or else,it will cause a compile-time error.
error:getRegistrationNumber() in taxi cannot override getRegistrationNumber() in Vehicle; Overridden method is final.


## Question 3: Polymorphism (Staff Payroll)

### How to Run
``` bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
Payslips:
```
EMP01 - Adu Gyamfi (Full-Time Staff): GHS 4500.0
EMP02 - Castello Lukeba (Full-Time Staff): GHS 5000.0
EMP03 - Kvicha Kvaratskellia (Hourly Staff): GHS 4562.5
EMP04 - Son Heug Min (Hourly Staff): GHS 2800.0
EMP05 - Jose Mourinho (Commission Staff): GHS 3500.0
EMP06 - Micheal Carrick (Intern): GHS 1200.0

Total Payroll: GHS 21562.5

Employee Descriptions:
Adu Gyamfi is a full-time salaried employee.
Castello Lukeba is a full-time salaried employee.
Kvicha Kvaratskellia is paid hourly with overtime above 160 hours.
Son Heug Min is paid hourly with overtime above 160 hours.
Jose Mourinho earns a base salary plus commission on sales.
Micheal Carrick is an intern receiving a monthly stipend.
```
Answers to README Questions
**Why Employee.toString() calls getRole() and calculatePay()**: 
Calling them inside toString() uses polymorphism, and that action will automatically allow Java to call each subclass's overridden version at runtime. 
If we choose to allow toString() read this.monthlySalary directly, HourlyEmployee would show GHS 0.0 instead of their hourly or overtime pay, and CommissionEmployee would only show their base salary without adding their sales commission.


## Question 4: Abstraction (Notification Dispatcher)

### How to Run
```bash
cd q4-abstraction
javac *.java
java NotificationTest


### Output:  
```
Scheduling notifications:
SMS to 0591234567 scheduled for 2026-12-31 09:00
SMS to 0247654321 scheduled for 2026-12-31 09:00
Email to rtabayateye@ug.edu.gh scheduled for 2026-12-31 09:00

Sending notifications:
[SMS] To: 0591234567 | Message: Your MoMo transfer was success... | Cost: GHS 0.05
[SMS] To: 0247654321 | Message: Dear student, please kindly re... | Cost: GHS 0.1
Invalid recipient for SMS: 34567
[EMAIL] To: rtabayateye@ug.edu.gh | Message: Welcome to the University of G... | Cost: GHS 0.02
Invalid recipient for EMAIL: rtabayateye-ug.edu.gh
[PUSH] To: device_token_abc123 | Message: IA grade posted for DCIT 201! | Cost: GHS 0.0

Total Estimated Cost: GHS 0.17
```

### Answers to README Questions.
** Why Notification is abstract instead of a plain class:Considering notifications as a whole,they represent a general concept that cannot be sent on their own because they do not know the channel, cost, or recipient format.These must be defined by specific subclasses like SMS, Email, or Push.
** Compiler error when trying new Notification(...):When we try to instantiate Notification directly it gives a compile-time error.
error:Notification is abstract;cannot be instantiated.

### AI Usage
I used an AI assistant to breakdown the assignment instructions, verify Java OOP concepts.Anytime I encounter an error I debug it with an AI assistant. In the process of writing the code, where I get confused, I allow AI assistant help me understand it and suggest a better way to write it.