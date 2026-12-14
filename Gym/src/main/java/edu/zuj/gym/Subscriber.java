package edu.zuj.gym;
import java.time.LocalDate;
import java.util.Calendar;

public class Subscriber extends Person {
private int SubYearStart ;
private int SubMonuthStart  ;
private int SubDayOfMounthStart ;
private int YearAddition ;
private int MonuthAddition;
private int DaysAddition;       

    public Subscriber() {
        super();
        SubYearStart = (Calendar.getInstance().get(Calendar.YEAR));
        SubMonuthStart = (Calendar.getInstance().get(Calendar.MONTH));
        SubDayOfMounthStart  = (Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
        YearAddition = 0 ;
        MonuthAddition=0;
        DaysAddition=0;
    }

    public Subscriber( String FirstName, String lastName, String Address, int BarthYear, String PhoneNumber,int SubYear, int Submonth, int SubDayOfMounth,int YearAddition,int MonuthAddition,int DaysAddition ) {
        super(FirstName, lastName, Address, BarthYear, PhoneNumber);
          setSubYearStart(SubYear);
          setSubMonuthStart(Submonth);
          setSubDayOfMounthStart(SubDayOfMounth);
          setYearAddition(YearAddition);
          setMonuthAddition(MonuthAddition);
          setDaysAddition(DaysAddition);
          
    }

 

    public int getsetSubYearStart() {
        
        return SubYearStart;
    }

    public void setSubYearStart(int SubYear) {
        if(SubYear>=(Calendar.getInstance().get(Calendar.YEAR)))
        this.SubYearStart = SubYear;
        else 
            System.out.println("year must be more or equal"+(Calendar.getInstance().get(Calendar.YEAR)));
    }

    public int getSubmonuthStart() {
        return SubMonuthStart;
    }

    public void setSubMonuthStart(int Submonth) {
        if(Submonth>=1&&Submonth<=12)
        this.SubMonuthStart = Submonth;
        else 
        System.out.println("Monuth must be between  1 and 12 ");
    }

    public int getSubDayOfMounthStart() {
        return SubDayOfMounthStart;
    }

    public void setSubDayOfMounthStart(int SubDayOfMounth) {
         if(SubDayOfMounth>=1&&SubDayOfMounth<=31)
        this.SubDayOfMounthStart = SubDayOfMounth;
         else
             System.out.println("DayOfMounth must be between  1 and 31 ");

    } 

    public int getYearAddition() {
        return YearAddition;
    }

    public void setYearAddition(int YearAddition) {
         if(YearAddition>=0&&YearAddition<=5)
        this.YearAddition = YearAddition;
         else
             System.out.println("to adding Year  must be between 0 and 5 Year");
             
    }

    public int getMonuthAddition() {
        return MonuthAddition;
    }

    public void setMonuthAddition(int MonuthAddition) {
        if(MonuthAddition>=0&&MonuthAddition<=12)
        this.MonuthAddition = MonuthAddition;
        else 
            System.out.println("to adding mounth  must be between 0 and 12 monuth");
        
    }

    public int getDaysAddition() {
        return DaysAddition;
    }

    public void setDaysAddition(int DaysAddition) {
        
        if (DaysAddition>=0&&DaysAddition<=99)
        this.DaysAddition = DaysAddition;
        else 
            System.out.println("to adding Days must be between 0 and 99 day");
        
    }
    
    
    public LocalDate getSubscribeDatewillStart(){
        
        LocalDate s = LocalDate.of(SubYearStart, SubMonuthStart, 1);
        s=s.plusDays(SubDayOfMounthStart-1);
           return s;
    
    }
     public LocalDate getSubscribeDatewillEnd(){
        
        LocalDate s = getSubscribeDatewillStart();
        int sumofdays = (YearAddition*365)+(MonuthAddition*30)+(DaysAddition);
        s=s.plusDays(sumofdays);
           return s;
    
    }
     public static void TableHedarForSubscriber(){

System.out.printf("%-15s%-15s%-15s%-15s%20s%n","Full Name","PhoneNumber","BarthYear","Subscribe Start","Subscribe End");

}
     public void PrintSubscriberbyRow(){
System.out.printf("%-15s",getFirstName()+" "+getLastName());
System.out.printf("%-15s",getPhoneNumber());
System.out.printf("%-15d",getBarthYear());
System.out.printf("%-15s",getSubscribeDatewillStart());
System.out.printf("%17s",getSubscribeDatewillEnd());


}

    @Override
    public String toString() {
        String r =  super.toString()+
                "\nSubscribe  Start: "+getSubscribeDatewillStart()
                +"\nSubscribe End  : "+getSubscribeDatewillEnd();
        
        return r ;
    }


        
}
