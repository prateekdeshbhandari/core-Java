package com.xworkz.checked_unchecked.unchecked;

public class AppStart
{
    public static void main(String[] args)  {// throws    Exception
           try {
               String str = "java";
               System.out.println(str.charAt(1));

               UnCheckedException un = new UnCheckedException();
               System.out.println("start try block...");
               un.body();
               System.out.println("after run this method...");


//        }catch (ArithmeticException e) {
//            System.out.println(e);
//           }catch (IndexOutOfBoundsException e) {
//               System.out.println(e);
//
//
//        }
           }catch (NullPointerException e){
            System.out.println("handal error.."+e);
        }
        System.out.println("after method  exiquting...");
    }
}
