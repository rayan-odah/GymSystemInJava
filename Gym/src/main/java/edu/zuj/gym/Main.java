
package edu.zuj.gym;


import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
      
           ArrayList<Employee> Emarr = new ArrayList<Employee>();
        
        ArrayList<Subscriber> Subarr = new ArrayList<Subscriber>();
        
         int choice =-1;
        Scanner sc =new Scanner(System.in);
        do {
        System.out.println("[ Employee (1) : Subscriber (2) : To exit from The program (0) ]");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
              PlayEmployee(Emarr);
                break; 
            
             case 2:
                 PlaySubscriber(Subarr);
                break;
            
            case 0:
                     System.out.println("end of programing ");
                break;
                 
                
            default:
                System.out.println("wrong choice");
                
        }
        
        }while(choice!=0);
    }
    
    
    public static void Menu(String s){
        System.out.println("what would you like to do");
        System.out.println("1-Add New "+s);
        System.out.println("2-Print all "+s);
        System.out.println("3-Delete an "+s);
        System.out.println("4-All information for an "+s);
        System.out.println("5-modifying "+s+" inforamtion");
        System.out.println("0-To exit from "+s+" section");

    }
  
    
    public static int readint(String s){
        
        Scanner sc = new Scanner(System.in);
        if(s!=null){
        System.out.println(s);
        }        
        int i = sc.nextInt();
        
        
        return i;
    
    }
     public static double readdouble(String s){
        
        Scanner sc = new Scanner(System.in);
         if(s!=null){
        System.out.println(s);
        } 
        double d = sc.nextDouble();
        
        
        return d;
    
    }
      public static String readString(String s){
        
        Scanner sc = new Scanner(System.in);
         if(s!=null){
        System.out.println(s);
        } 
        String d = sc.nextLine();
        
        
        return d;
    
    }
    public static void PlayEmployee(ArrayList<Employee> arr){
         int choice = -1 ;
         do {
             
          Menu("Employee");
          choice =readint(null);
          
             switch (choice) {
                 case 1:
                     AddNewEmployee(arr);
                     break;
                 case 2:
                     PrintAllEmployee(arr);
                     break;
                 case 3:
                      DeleteEmployee(arr);
                     break;
                 case 4:
                      AllInformationForAnEmployee(arr);
                     break;
                 case 5:
                      ModifyingInforamtionAnEmployee(arr);
                     break;
                 case 0:
                     break;
                    
                 default:
                     System.out.println("Wrong choice");
             }
          
             
         } while (choice != 0);
          
     
     }
    public static int SearchByNameEmployee(ArrayList<Employee> arr,String Name){
    
    for(int i=0;i<arr.size();i++){
        if(arr.get(i).getFirstName().equalsIgnoreCase(Name)||arr.get(i).getLastName().equalsIgnoreCase(Name))
            return i ; 
    }
            return -1 ;
    }
    public static void AddNewEmployee(ArrayList<Employee> arr){
    Employee e = new Employee();
       while (e.setFirstName(readString("Enter First name"))==false);
       e.setLastName(readString("Enter Last name"));
       e.setAddress(readString("Enter Employee address"));
       e.setBarthYear(readint("Enter Employee BarthYear"));
       e.setPhoneNumber(readString("Enter Employee PhoneNumber"));
       e.setSalary(readdouble("Enter Employee Salary"));
       e.setBonus(readdouble("Enter Employee Bonus"));
       arr.add(e);
        System.out.println("****New-Employee-is-added****\n");
       
        
    }
    public static void PrintAllEmployee(ArrayList<Employee> arr){
    
    Employee.TableHedarForEmployee();
    for(int i=0;i<arr.size();i++ ){
    arr.get(i).PrintEmployeebyRow();  
    System.out.println("\n");
    }
    }
    public static void DeleteEmployee(ArrayList<Employee> arr){
    if(arr.isEmpty()){
            System.out.println("There are no employees");
    }
    else {
    int in = SearchByNameEmployee(arr,readString("enter Employee first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
        arr.remove(in);
        System.out.println("Employee deleted");
        
    }
    }
    
    }
    public static void AllInformationForAnEmployee(ArrayList<Employee> arr){
        
     if(arr.isEmpty()){
            System.out.println("There are no employees");
    }
     else{
      int in = SearchByNameEmployee(arr,readString("enter Employee first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
        
        System.out.println("*************************");
        System.out.println(arr.get(in).toString());
        System.out.println("*************************\n");   
    }
     }
    
    }
    public static void ModifyingInforamtionAnEmployee(ArrayList<Employee> arr){
    if(arr.isEmpty()){
            System.out.println("There are no employees");
    }
    else{
      int in = SearchByNameEmployee(arr,readString("enter Employee first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
        int choice=-1;
        do{ choice = readint("What do you want to change [1]FirstName [2]LastName [3]Address [4]BarthYear"
                + " [5]PhoneNumber [6]Salary [7]Bonus [8]Exit");
        switch (choice) {
            case 1:
                arr.get(in).setFirstName(readString("Enter New First Name"));
                break;
            case 2:
              arr.get(in).setLastName(readString("Enter New Last Name"));
                break;
            case 3:
                arr.get(in).setAddress(readString("Enter New Address"));
                break;
            case 4:              
                arr.get(in).setBarthYear(readint("Enter New BarthYear"));
                break;
            case 5:                
                arr.get(in).setPhoneNumber(readString("Enter New PhoneNumber"));
                 break;
            case 6:
                arr.get(in).setSalary(readdouble("Enter New Salary"));
                break;
            case 7:
                arr.get(in).setBonus(readdouble("Enter New Bonus"));
                break;
            case 8:
                System.out.println("Modifications are out");
                break;
                
            default:
                System.out.println("Wrong Choice");
        }
        }while(choice!=8);         
            
        
    }
     }
    
    
    }
    
    
    public static void PlaySubscriber(ArrayList<Subscriber> arr){
         int choice = -1 ;
         do {
        Menu("Subscriber");
        choice =readint(null);
    switch (choice) {
                 case 1:
                     AddNewSubscriber(arr);
                     break;
                 case 2:
                     PrintAllSubscriber(arr);
                     break;
                 case 3:
                      DeleteSubscriber(arr);
                     break;
                 case 4:
                      AllInformationForAnSubscriber(arr);
                     break;
                 case 5:
                      ModifyingInforamtionAnSubscriber(arr);
                     break;
                 case 0:
                     break;
                    
                 default:
                     System.out.println("Wrong choice");
             }
          
             
         } while (choice != 0);
    
    
    }
    public static int SearchByNameSubscriber(ArrayList<Subscriber> arr,String Name){
    
    for(int i=0;i<arr.size();i++){
        if(arr.get(i).getFirstName().equalsIgnoreCase(Name)||arr.get(i).getLastName().equalsIgnoreCase(Name))
            return i ; 
    }
            return -1 ;
    }
    public static void EditOrAddِASubscription(Subscriber e){
    e.setSubYearStart(readint("Enter Subscribe Year Will Start"));
      e.setSubMonuthStart(readint("Enter Subscribe Mounth Will Start"));
      e.setSubDayOfMounthStart(readint("Enter Subscribe Day of Mounth Will Start"));
      int choice = -1 ;
      do{
          choice =readint("Choose the subscription duration [1]Years [2]Monuths [3]Days");
        switch (choice) {
            case 1:
                e.setYearAddition(readint("How many Years is the subscription period  between 1 - 5 year?"));
                break;
            case 2:
                e.setMonuthAddition(readint("How many Monuths is the subscription period  between 1 - 12 Monuth ?"));
                break;
            case 3:
                e.setDaysAddition(readint("How many Days is the subscription period  between 1 - 99 Day ?"));
                break;
                
            default:
                System.out.println("wrong choice");
                
        }
      }while(choice!=1&&choice!=2&&choice!=3);
    
    }
    public static void AddNewSubscriber(ArrayList<Subscriber> arr){
    Subscriber e = new Subscriber();
       e.setFirstName(readString("Enter First name"));
       e.setLastName(readString("Enter Last name"));
       e.setAddress(readString("Enter Subscriber address"));
       e.setBarthYear(readint("Enter Subscriber BarthYear"));
       e.setPhoneNumber(readString("Enter Subscriber PhoneNumber"));
       EditOrAddِASubscription(e);
       arr.add(e);
        System.out.println("****New-Subscriber-is-added****\n");
       
        
    }
    public static void PrintAllSubscriber(ArrayList<Subscriber> arr){
    Subscriber.TableHedarForSubscriber();
    for(int i=0;i<arr.size();i++ ){
    arr.get(i).PrintSubscriberbyRow();
    System.out.println("\n");
    }
        
    }
    public static void DeleteSubscriber(ArrayList<Subscriber> arr){
    if(arr.isEmpty()){
            System.out.println("There are no employees");
    }
    else {
    int in = SearchByNameSubscriber(arr,readString("enter Subscriber first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
        arr.remove(in);
        System.out.println("Subscriber deleted");
        
    }
    }
    
    }
    public static void AllInformationForAnSubscriber(ArrayList<Subscriber> arr){
        
     if(arr.isEmpty()){
            System.out.println("There are no Subscriber");
    }
     else{
      int in = SearchByNameSubscriber(arr,readString("enter Subscriber first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
        
        System.out.println("*************************");
        System.out.println(arr.get(in).toString());
        System.out.println("*************************\n");   
    }
     }
    
    }
    public static void ModifyingInforamtionAnSubscriber(ArrayList<Subscriber> arr){
    if(arr.isEmpty()){
            System.out.println("There are no Subscriber");
    }
    else{
      int in = SearchByNameSubscriber(arr,readString("enter Employee first name or last name"));
    if(in==-1)
            System.out.println("Name Not found");
    else{
         int infoorsub = -1;
        do{
        infoorsub = readint("What do you want to change [1]Subscriber information  [2]Subscription information  [3]Exit");
        if(infoorsub==1){
        int choice=-1;
        do{ choice = readint("What do you want to change [1]FirstName [2]LastName [3]Address [4]BarthYear"
                + " [5]PhoneNumber [6]Exit");
        switch (choice) {
            case 1:
                arr.get(in).setFirstName(readString("Enter New First Name"));
                break;
            case 2:
              arr.get(in).setLastName(readString("Enter New Last Name"));
                break;
            case 3:
                arr.get(in).setAddress(readString("Enter New Address"));
                break;
            case 4:              
                arr.get(in).setBarthYear(readint("Enter New BarthYear"));
                break;
            case 5:                
                arr.get(in).setPhoneNumber(readString("Enter New PhoneNumber"));
                 break;
            case 6:
                System.out.println("Modifications are out");
                break;
                
            default:
                System.out.println("Wrong Choice");
        }
        }while(choice!=6); 
        }
        else if (infoorsub == 2 ) 
            EditOrAddِASubscription(arr.get(in));
        
            
        }while(infoorsub!=1&&infoorsub!=2&&infoorsub!=3);
    }
     }
    
    
    }
}
