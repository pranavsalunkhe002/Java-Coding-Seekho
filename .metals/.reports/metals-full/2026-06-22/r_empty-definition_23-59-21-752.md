error id: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java:java/lang/Thread#start().
file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java
empty definition using pc, found symbol in pc: java/lang/Thread#start().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1408
uri: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java
text:
```scala
import java.util.*;

class Account {
    int bal;

    Account(int b) {
        bal = b;
    }
    
    public boolean isSuffi(int with) {
        if (bal >= with)
            return true;
        else 
            return false;
    }

    // This method is now safely inside the Account class body
    public synchronized void withdraw(int with, String name) {
        if (isSuffi(with)) {
            bal = bal - with;
            System.out.println(name + ": Withdrawal Successful");
            System.out.println("Current Balance is: " + bal);
        } else {
            System.out.println("Insufficient Balance for " + name);
        }
    }
} // Account class ends here

class Customer implements Runnable {
    Account h1;
    String Name;
    
    Customer(Account g1, String s1) {
        h1 = g1;
        Name = s1;
    }
    
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println(Name + ", Enter Amount: ");
        int amt = sc.nextInt();
        
        h1.withdraw(amt, Name);
    }
}

class ThreadFull {
    public static void main(String[] args) {
        Account A1 = new Account(75000);
        Customer C1 = new Customer(A1, "Pranav");
        Customer c2 = new Customer(A1, "Pooja");
        
        Thread t1 = new Thread(C1);
        Thread t2 = new Thread(c2);
        
        t1.st@@art();
        t2.start();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Thread#start().