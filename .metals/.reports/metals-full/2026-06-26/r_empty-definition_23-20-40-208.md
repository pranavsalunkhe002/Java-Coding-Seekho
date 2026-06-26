error id: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ExceptExe.java:java/io/PrintStream#println(+6).
file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ExceptExe.java
empty definition using pc, found symbol in pc: java/io/PrintStream#println(+6).
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 181
uri: file:///C:/Users/Pranav/OneDrive/Desktop/Java%20Cooding%20seekho/ExceptExe.java
text:
```scala
public class ExceptExe {
    public static void main(String[] args)
    {
        String s1="Pranav";
        try{
        System.out.println(s1.length());
        System.out.@@println(5/1.5);
        }
        catch(NullPointerException e)
        {
            System.out.println("Null Pointer Exception");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Arithmatic exception");
        }
    }
    
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/io/PrintStream#println(+6).