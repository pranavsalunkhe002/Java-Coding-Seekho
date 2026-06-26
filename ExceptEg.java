public class ExceptEg {
    public static void main(String [] args)
    {
  int cb=1400000;
  int wb=5000000;
  try{
    if(cb<wb){
    throw new ArithmeticException("Insufficient Balance");
    }
  cb=cb-wb;
  System.out.println("Transaction Successful");
  System.out.println("Current Balance is"+cb);
  }
  catch (Exception e)
  {
    System.out.println(e.getMessage());
System.out.println("Current Balance is"+cb);
  }
    }
}
