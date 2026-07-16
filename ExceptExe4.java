import java.io.*;
class ExceptExe4
{
    public static void main(String args[]) throws Exception
    {
        
        System.out.println("A");
        try{
        throw new IOException("it was not found");
        }
        catch(Exception e)

        {
System.out.println(e.getMessage());
        }
       
    }
}