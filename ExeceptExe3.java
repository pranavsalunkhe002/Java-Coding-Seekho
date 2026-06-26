public class ExeceptExe3 {
    

    public static void main(String[] args)
    {
        System.out.println("A");
        System.out.println(5/0);
        String s1=null;
        try{
        System.out.println(s1.length());
        System.out.println(5/1.5);
        }
       
        catch(ArithmeticException e)
        {
         
        }
        finally{
        System.out.println("B");
        }
    }
    
}
