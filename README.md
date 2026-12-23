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