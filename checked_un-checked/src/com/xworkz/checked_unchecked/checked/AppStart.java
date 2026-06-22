package com.xworkz.checked_unchecked.checked;

import java.io.*;


public class AppStart {
    public static void main(String[] args){//throws  Exception {

        try {
            CheckException checkException=new CheckException();
            System.out.println("start exception...");
            FileReader fis = new FileReader("OneDrive\\Desktop\\X-works Intenship\\JDBC\\software.xlsx");
            System.out.println("after the error occer...");
            checkException.checked(2);

            int dta=fis.read();
            System.out.println(dta);

        } catch (Exception e) {
            System.out.println(e);
            System.out.println("exception handald...");
        }
        System.out.println("after method ...");
    }
}