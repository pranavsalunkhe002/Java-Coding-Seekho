public class ExceptExe {
    public static void main(String[] args)
    {
        String s1="Pranav";
        try{
        System.out.println(s1.length());
        System.out.println(5/1.5);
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
