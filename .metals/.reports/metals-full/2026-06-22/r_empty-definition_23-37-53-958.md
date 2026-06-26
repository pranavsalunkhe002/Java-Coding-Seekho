error id: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ThreadFull.java:
file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ThreadFull.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 128
uri: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ThreadFull.java
text:
```scala
import java.util.*;
Accountss Account {
int bal;
String name;
Account(int b)
{
    bal=b;
    //name=s1;
}
void isSuffi@@()
{

}
public boolean balance(int with)
{
    if(bal>with)
    return true;
    else 
        return false;
}
}
public void withdraw(int with)
{
  bal=bal-with;
  System.out.println("withdrawl Successfull");
  System.out.println("Current Balance is :"+bal);
}
class Customer implements Runnable
{
    Account h1;
    String Name;
  Customer(Account g1,String s1)
  {
  h1=g1;
  Name=s1;
  }
  @Override
  public void run() {
      
      Scanner sc=new Scanner(System.in);
      System.out.println(s1+"Enter Amount");
      int amt=sc.nextInt();
      if(h1.isSuffi(amt))
      {
        h1.withdraw(amt);
      }
      else
      {
        System.out.println("Insufficient Balance");
      }
  }
}
public class ThreadFull {
    public static void main(String[] args)
    {
        
     Account A1=new Account(75000);
     Customer C1=new Customer(A1,"Pranav");
    Customer c2=new Customer(A1,"Pooja");
    Thread t1=new Thread();
    Thread t2=new Thread();
    t1.start();
    t2.start();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 