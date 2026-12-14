
package edu.zuj.gym;

public class Employee extends Person {
    private double Salary ;
    private double Bonus;

    public Employee() {
        super();
        Salary = 220;
        Bonus=0; 
    }

    public Employee( String FirstName, String lastName, String Address, int BarthYear, String PhoneNumber,double Salary, double Bonus) {
        super(FirstName, lastName, Address, BarthYear, PhoneNumber);
        setSalary(Salary);
        setBonus(Bonus);
        
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double Salary) {
        if(Salary>=220)
        this.Salary = Salary;
        else 
            System.out.println("Salary must be more or equal 220");
    }

    public double getBonus() {
        
        return Bonus;
    }

    public void setBonus(double Bonus) {
        if(Bonus>0)
        this.Bonus = Bonus;
        else 
            System.out.println("Bonus must be more than 0");
    }
    public double getTax(){
    double r =Salary + Bonus ;
    if(r>750&&r<=1000)
        return r*0.001;
    else if (r>1000&&r<=2000)
        return r*0.030;
    else if (r>2000)
        return r*0.10;
    else 
        return 0 ;
    }
public double NetSalary(){
    
return (Salary+Bonus) - getTax() ;

}
public static void TableHedarForEmployee(){

System.out.printf("%-15s%-15s%-15s%-15s%n","Full Name","Phone Number","Barth Year","Net Salary");

}
public void PrintEmployeebyRow(){
System.out.printf("%-15s",getFirstName()+" "+getLastName());
System.out.printf("%-15s",getPhoneNumber());
System.out.printf("%-15d",getBarthYear());
System.out.printf("%-15f",NetSalary());




}
    @Override
    public String toString() {
        String s =  super.toString()+
                    "\nSalary:"+Salary+
                    "\nBonus:"+Bonus+
                    "\nTax:"+getTax()+
                    "\nNetSalary:"+NetSalary() ; 
        return s ;
    
    }


    
}
