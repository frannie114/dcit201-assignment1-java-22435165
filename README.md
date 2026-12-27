# dcit201-assignment1-java-22435165
DCIT 201 Assignment 1: OOP in Java
Name: Wilson Francisca Naa Ayorkor
Student ID: 22435165
Repository: https://github.com/frannie114/dcit201-assignment1-java-22435165.git

Question 1: Encapsulation
How to run;
cd q1-encapsulation
javac *.java
java WalletTest

Output;
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Withdraw: true
Transfer: true
Over balance: false
Over daily limit: false
PIN change: true
Caught: Invalid phone number
Afia Konadu (024****657): GHS 6650.00
Yaw Badu (020****345): GHS 300.00

Answers;
There is no seBalance() because anyone could set any amount and skip the rules.
The balance only changes through deposit, withdraw and transfer, where each request is checked. There is no getPin() because the PIN is confidential; the class only checks if the given PIN matches.
If balance were public, other code could write wallet.balance = 1000000; or make it negative, without a PIN, without the daily limit and without counting a transaction.


Question 2: Inheritance
How to run;
cd q2-inheritance
javac *.java
java VehicleTest

Output;
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20km: GHS 42.00
Reg: AS-1111-22 | Capacity: 45 | Company: STC
Fare for 20km: GHS 50.00
Reg: GW-2222-25 | Capacity: 35 | Company: VIP | Wi-Fi: Yes
Fare for 20km: GHS 75.00

Answers;
Class hierarchy:
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Trying to override getRegistrationNumber() in Taxi gives:

Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    @Override public String getRegistrationNumber() {
                            ^
  overridden method is final
1 error

The method is declared final in Vehicle, so no subclass may override it. This guarantees every vehicle reports its registration number in the same way. I removed the override afterwards.

Question 3: Polymorphism
How to run;
cd q3-polymorphism
javac *.java
java PayrollTest

Output;
S01 | Esi | Salariesd | GHS 4000.00
H01 | Yaw | Hourly | GHS 3500.00
C01 | Abena | Commission | GHS 2500.00
I01 | Kojo | Intern | GHS 1200.00
Total: 11200.0
Bonus (10%): 400.0
Bonus (15%): 600.0
Esi is on a fixed amountYaw worked 170.0 hours Abena sold GHS 10000.0Kojo is on a fixed amount

Answers;
Compile-time polymorphism: the two overloaded calculateBonus methods in Payroll. The compiler chooses one from the arguments given.
Run-time polymorphism: calculatePay() and getRole() are overriden in the subclasses, and are called through Employee references in toString(), totalPayroll() and calculateBonus().
Each employee prints the correct role although the array type is Employee[] because Java uses dynamic binding: for an instance method, the version that runs depends on the object's actual class, not on the type of the variable holding it.

Question 4: Abstraction
How to run;
cd q4-abstraction
javac *.java
java NotificationTest

Output;
SMS to 0241325467: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Email to afia@st.ug.edu.gh: Exams start soon (GHS 0.00)
Push to tok_12345678: Check the portal (GHS 0.00)
FAILED: invalid recipient 234
Total cost: GHS 0.10
SMS to 0241325467 scheduled for 2027-01-10 09:00
Email to afia@st.ug.edu.gh scheduled for 2027-01-10 09:00

Answers;
Writing Notification n = new Notification("0241234567", "Hi"); in main gives:

NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error

An abstract class cannot be instantiated: getChannel, isValidRecipient and getCost have no bodies, so a plain Notification would be incomplete. I removed the line afterwards.
Notification is an abstract class because all channels are kinds of notification and share fields, a constructor,getters and the send() method. Schedulable is an interface because it describes an extra ability that only some channels have(SMS and email, not push). A class can  extend only one class but can implement several interfaces.


Use of AI tools;
I used ChatGPT, an AI tool to help eith the setup,to understand errors I made when coding and to explain and understand concepts. 