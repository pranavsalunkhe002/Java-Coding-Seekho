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

   
    public  void withdraw(int with, String name) {
        if (isSuffi(with)) {
            bal = bal - with;
            System.out.println(name + ": Withdrawal Successful");
            System.out.println("Current Balance is: " + bal);
        } else {
            System.out.println("Insufficient Balance for " + name);
        }
    }
} 

class Customer implements Runnable {
    Account h1;
    String Name;
    
    Customer(Account g1, String s1) {
        h1 = g1;
        Name = s1;
    }
    
    public void run() {
        synchronized(h1){
        Scanner sc = new Scanner(System.in);
        System.out.println(Name + ", Enter Amount: ");
        int amt = sc.nextInt();
        
        h1.withdraw(amt, Name);
        }
    }
}

public class ThreadFull {
    public static void main(String[] args) {
        Account A1 = new Account(75000);
        Customer C1 = new Customer(A1, "Pranav");
        Customer c2 = new Customer(A1, "Pooja");
        
        Thread t1 = new Thread(C1);
        Thread t2 = new Thread(c2);
        
        t1.start();
        t2.start();
    }
}
