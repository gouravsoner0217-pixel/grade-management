import java.util.Scanner;
    

public class  StudentGradeManagement {

public static void main(String[]args){

 
Scanner sc = new Scanner(System.in);
System.out.print(" how many Stundent in class : ");

int size = 100;
System.out.println();

 int[] rno = new int[size];
 String[] name = new String[size];
 int[] hindi = new int[size];
 int[] english = new int[size];
 int[] science = new int[size];
 int count = 0;

while (true){
 
System.out.println("========>Student Grade Management System<========");
 System.out.println("\n"); 

 System.out.println("1. Add Student");
 System.out.println("2. Display Student");
 System.out.println("3. Search Student");
 System.out.println("4. Update Student");
 System.out.println("5. Delete Student");
 System.out.println("6. Exit");
 int choice = sc.nextInt();


 switch(choice){
 case 1: 
        while(true){
        if(count >= size){
        System.out.println(" Student list is full ;");
   }else{
         System.out.print("Enter  Student Roll Number:");
         int newRoll = sc.nextInt();
         sc.nextLine();
         rno[count] = newRoll;

          
        System.out.print("Enter Student Name: ");
          name[count]=sc.nextLine();
        
        System.out.print("Enter  Student  hindi Marks: ");
         hindi[count]= sc.nextInt();
        
         System.out.print("Enter  Student english  Marks: ");
         english[count]= sc.nextInt();

      
         System.out.print("Enter  Student science  Marks: ");
         science[count]= sc.nextInt();
   
             
         if(hindi[count]<0 ||hindi[count] > 100 ||
            english[count]<0 || english[count] > 100||
            science[count]<0 || science[count]>100){
             System.out.println(" Enter   valid Number");
       
           }else{
             count++;
          System.out.println(" Student added successfully : ");
     
         }
      System.out.println("Do you want to  add another student ? (yes / no ) : ");
      sc.nextLine();
      String choiceAdd = sc.nextLine();
      if(!choiceAdd.equals("yes")) {
        break;
      }
       }    
    } 
 
  break;

 case 2:
         if(count == 0){
          System.out.println("No students to display");
       } else{
         System.out.println("\nRno\tName\tHindi\tEnglish\tScience\tTotal\tAverage\tGrade");
         
      for(int i = 0 ; i <count;i++){
      int total = hindi[i] + english[i] + science[i];
      double avg = total / 3.0;
    
      String grade ;
     
     if(avg >= 90) grade = " A+";
     else if(avg>=80)grade = "A";
     else if(avg>=70)grade = "B";
     else if(avg>=60)grade = "C";
     else if(avg>=50)grade = "D";
     else grade = "F";
   System.out.println(rno[i] + "\t" + name[i] + "\t" + hindi[i] + "\t" + english[i] + "\t" + science[i] + "\t" + total + "\t" + avg + "\t" + grade);


  }

  
}
        

break;
case 3 :
System.out.println(" Enter a Roll Number to Search : ");
int rollsearch = sc.nextInt();
boolean found = false;
for(int i = 0; i < count; i++){
  if(rno[i] == rollsearch) {
    found = true;
    System.out.println(" Name Found : ");
    System.out.println("Name : " + name[i]);
    System.out.println("Hindi : " + hindi[i]);
    System.out.println("English : " + english[i]);
    System.out.println("Science : " + science[i]);
    break;
  }
}
if(!found) System.out.println("Student Not Found ! ");
break;
  case 4 :
System.out.println("Enter Roll Numbrer to Update : ");
int rollupdate = sc.nextInt();
boolean update = false;
for(int i = 0; i < count; i++){
if(rno[i] == rollupdate){
  System.out.println("Enter New Marks : ");
  System.out.println("Hindi :");
  hindi[i] = sc.nextInt();
  System.out.println("English : ");
  english[i] = sc.nextInt();
  System.out.println("Science : ");
  science[i] = sc.nextInt();
  System.out.println(" Marks Updated successfully ");
  update = true;
break;
}
}
if(! update) System.out.println("Student Not Found !");
break;
case 5 :
System.out.println("Enter Roll Number to Delete : ");
int rolldelete = sc.nextInt();
boolean deleted = false;
if(count == 0){
  System.out.println("No Student to Delete !");
  break;
}
for(int i = 0; i < count; i++){
  if(rno[i] == rolldelete){
for(int j = 0; j < count - 1; j++){
  rno[i] = rno[j + 1];
  name[i] = name[j + 1];
  hindi[i] = hindi[j + 1];
  english[i] = english[j + 1];
  science[i] = science[j + 1];
}
count--;
System.out.println("Student Deleted Successfully ");
deleted = true;
break;
  }
}

if(! deleted) System.out.println("Student Not Found !");
break;


    case 6:
    System.out.println("Exiting program...Thankyou! ");
    return;
    default :
    System.out.println("Invalid Choice! try Again Later ");
            } 
      
         }

        } 
    }



  
  
  
   

