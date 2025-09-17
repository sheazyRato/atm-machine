##ATM Java Console Application

This is a Java console-based ATM application that allows users to perform basic banking tasks like withdrawing and depositing. The application mimics the real ATM machine with a user-friendly interface with the terminal.



##FEATURES:
1. User Authentication: Users must enter a valid ATM number and PIN to acces the system. (There is a predefined ATM number and PIN.) The account will be locked after 3 failed login attempts

2. View Available Balance: Displays the current balance in the user account

3. Withdraw Account: Users are able to withdraw money from their account

4. Deposit Amount: Users are able to deposit money into their account

5. View Transaction History: Users will be able to view all previous transactions made with amounts and descriptions.

6. Exit: Users will be able to terminate the program safely.



##How to Use

1. Run the Program: Compile MainClass.java on an IDE or commandline.
    javac MainClass.java
    java MainClass
2. Login: Enter the predefined ATM numbers and PINs
    Account Number: 123456789 | PIN: 1234 | Balance: 1000.0
    Account Number: 987654321 | PIN: 4321 | Balance: 5000.0
3. Choose Any of the Operations:
    1. View Available Balance
    2. Withdraw Amount
    3. Deposit Amount
    4. View Transaction History
    5. Exit
4. Exit: Enter 5 when ready to exit



##Implementation Details
Language: Java
Input Handling: Scanner class for reading input
Data Storage: Account class holds account number, PIN, balance, and transactions. Map<Integer, Account> stores multiple accounts
Transaction Managment: Each transaction stored in a List<string> per account
Error Handling: Invalid menu choice, Terminate if given invalid login, Insufficient balance
Security: 3 Attempts PIN retry limit. Account locked after failed logins
Testing: 

