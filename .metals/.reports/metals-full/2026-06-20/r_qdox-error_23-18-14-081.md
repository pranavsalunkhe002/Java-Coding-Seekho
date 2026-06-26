error id: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Thread12.java
file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Thread12.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[29,5]

error in qdox parser
file content:
```java
offset: 463
uri: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Thread12.java
text:
```scala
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
    string m1
    C@@ustomer(Account j1){
    x1=j1;
    }
    public void run()
    {
        Scanner Sc= new Scanner(System.in);
        System.out.println("enter The amount");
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

QDox parse error in file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/Thread12.java