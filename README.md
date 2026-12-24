# Smart Banking System

Run the same in-memory account service from a console or Swing desktop window.
This educational simulation accepts fictional accounts. It has no connection
to a bank or payment network.

## Verify in a clean build directory

Use a JDK 17 installation and a POSIX shell. Compile from source to avoid
loading old class files from the repository.

```sh
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out AuthCheck
java -cp out com.banking.Main
# Or launch the desktop application
java -cp out com.banking.gui.BankingGUI
```

[BankService](src/main/java/com/banking/services/BankService.java) owns registration
and lookup. [Customer](src/main/java/com/banking/models/Customer.java) verifies a
password. [AuthCheck](src/test/java/AuthCheck.java) exercises duplicate account
rejection, a failed login and a successful login.

## Author
Abdullah

## Login and account lifetime

Console and Swing registration call BankService.registerCustomer. The account number
indexes an in-memory Customer. Each customer stores a random 16-byte salt and a
256-bit PBKDF2-HMAC-SHA256 verifier (600,000 iterations). Login re-derives the
verifier and compares it using MessageDigest.isEqual. No network token is issued.
Closing the process discards accounts. Rebuild from source before running.
