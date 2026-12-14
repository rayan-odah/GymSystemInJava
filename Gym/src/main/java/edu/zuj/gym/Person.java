

package edu.zuj.gym;

import java.util.Calendar;


public class Person {
 
    private String FirstName ;
    private String lastName ;
    private String Address ;
    private int BarthYear;
    private String PhoneNumber;
    

    public Person() {
        
        FirstName="unknown";
        lastName="unknownn";
        Address="Jordan";
        BarthYear=(Calendar.getInstance().get(Calendar.YEAR)-18);
        PhoneNumber="0700000000";
        

    }

    public Person(String FirstName, String lastName, String Address,  int BarthYear, String PhoneNumber) {
        setFirstName(FirstName);
        setLastName(lastName);
        setAddress(Address);
        setBarthYear(BarthYear);
        setPhoneNumber(PhoneNumber);
        
        
    }

    public String getFirstName() {
        return FirstName;
    }

    public boolean setFirstName(String FirstName) {
        
        if(FirstName!=null&&FirstName.length()>=3){
        this.FirstName = FirstName;
        return true;
        }
        else{ 
            System.out.println("invalid FirstName");
        return false; 
    }
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if(lastName!=null&&lastName.length()>=3){
        this.lastName = lastName;
        }
   else 
          System.out.println("invalid lastName");
        
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
         if(lastName!=null&&Address.length()>=10){
        this.Address = Address;
         }
         else 
          System.out.println("Invalid address,The address must be more than 10 characters long.");
   
    }

    public String getPhoneNumber() {
        
        return PhoneNumber;
    }

    public void setPhoneNumber(String PhoneNumber) {
        if(PhoneNumber!=null&&10==PhoneNumber.length()) {
            if(PhoneNumber.startsWith("077")||PhoneNumber.startsWith("078")||PhoneNumber.startsWith("079"))
             this.PhoneNumber = PhoneNumber;
        }
        else
         System.out.println("Invalid PhoneNumber ,The PhoneNumber must be 10 number and start 077 or 078 or 079 .");
        
    }



    public int getBarthYear() {
        return BarthYear;
    }

    public void setBarthYear(int BarthYear) {
        if(BarthYear<=Calendar.getInstance().get(Calendar.YEAR)-18&&BarthYear>=1900){
            
             this.BarthYear = BarthYear;
        }
        else
            System.out.println("BarthYear must be less than or equal "+(Calendar.getInstance().get(Calendar.YEAR)-18));
        
    }
    
 private int Age (){
 
        return (Calendar.getInstance().get(Calendar.YEAR)-BarthYear);
 
 } 
    @Override
    public String toString() {
        return  "FirstName:" + FirstName 
                +"\nlastName:" + lastName + 
                "\nAddress:" + Address + 
                "\nBarthYear:" + BarthYear + 
                "\nAge:"+ Age() +
                "\nPhoneNumber:" + PhoneNumber ;
    }
    
    
 
}
