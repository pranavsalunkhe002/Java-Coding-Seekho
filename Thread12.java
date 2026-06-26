import java.util.Scanner;

class Account {
  int bal;
  Account(int b)
  {
   bal=b;
  }
    boolean isSuffi(int w)
  {
    if (bal>w){
        return true;
    }
    else {
        return false;
    }
  }
   void withdraw(int amt)
  {
    bal=bal-amt;
    System.out.println("Transaction Succefully");
      System.out.println("Current Balance is"+bal);
}
}
class Customer implements Runnable {
   
    Account x1;
    String m1;
    Customer(Account j1,String h1){
    x1=j1;
    m1=h1;
    }
    public void run()
    {
        Scanner Sc= new Scanner(System.in);
        synchronized(x1)
        {
        System.out.println("enter The amount"+m1+":");
        int amt=Sc.nextInt();
        if(x1.isSuffi(amt))
        {
            x1.withdraw(amt);
        }
        else{
            System.out.println("Insufficient Balance");
        }
    }
    }


}



public class Thread12 {
    public static void main(String[] args) {
     Account AC1=new Account(50000);  
     Customer C1= new Customer(AC1,"Amit"); 
     Customer c2=new Customer(AC1,"Sumit");

       Thread t1 = new Thread(C1);
        Thread t2 = new Thread(c2);
        
        t1.start();
        t2.start();

    }
}
