class FaceBook{
static String firstName;
static String lastName;
static String gendar;
static String emailId;

public static boolean createAccounts(String fName,String lName,String g,String eId){
boolean isAcontcreated=false;
boolean isFirstName=false;
boolean isLastName=false;
boolean isgendar=false;
boolean isemail=false;
boolean ispassword=false;
if(fName!=null&&!fName.isEmpty()){
System.out.println("sore name is valid or not");
firstName=fName;
isFirstName=true;
System.out.println("sore name is valid");
}
else{
System.out.println("sore name is not valid");
}
if(lName!=null&&!lName.isEmpty()){
System.out.println("sore last name is valid or not");
lastName=lName;
isLastName=true;
System.out.println("sore last name is valid");
}
else{
System.out.println("sore last name is not valid");
}
if(g!=null&&!g.isEmpty()){
System.out.println("sore gendar is valid or not");
gendar=g;
isgendar=true;
System.out.println("sore gendar  is valid");
}
else{
System.out.println("sore gendar  is not valid");
}
if(eId!=null&&!eId.isEmpty()){
System.out.println("sore email is valid");
emailId=eId;
isemail=true;
System.out.println("soreemail is valid");
}
else{
System.out.println("sore email is not valid");
}
if(isLastName==true&&isLastName==true&&isgendar==true&&isemail==true){
 isAcontcreated=true;
}
return isAcontcreated;
}
public static void getDetails(){
System.out.println("first name is "+firstName);
System.out.println("first name is "+lastName);
System.out.println("first name is "+gendar);
System.out.println("first name is "+emailId);
}
}