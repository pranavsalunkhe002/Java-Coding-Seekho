error id: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java
file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[2,1]

error in qdox parser
file content:
```java
offset: 22
uri: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java
text:
```scala
import java.util.*;
A@@ccountss Account {
int bal;
String name;
Account(int b)
{
    bal=b;
    //name=s1;
}
void isSuffi()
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

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	java.base/java.lang.Thread.run(Thread.java:842)
```
#### Short summary: 

QDox parse error in file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Account.java