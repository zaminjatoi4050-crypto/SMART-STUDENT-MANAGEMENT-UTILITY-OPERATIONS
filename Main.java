import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Student Name is :- ");
        String name = sc.nextLine();
        
        System.out.print("Student Rollno is :- ");
        String rollNo = sc.nextLine();
        
        System.out.print("Student class is :- ");
        String ClassName = sc.nextLine(); // Class → ClassName to avoid keyword
        
        System.out.print("Enter subj 1 marks :-");
        int subj1 = sc.nextInt();
        
        System.out.print("Enter subj 2 marks :-");
        int subj2 = sc.nextInt();
        
        System.out.print("Enter subj 3 marks :-");
        int subj3 = sc.nextInt();
        
        System.out.print("Enter subj 4 marks :-");
        int subj4 = sc.nextInt();
        
        System.out.print("Enter subj 5 marks :-");
        int subj5 = sc.nextInt();
        
        int total = subj1 + subj2 + subj3 + subj4 + subj5;
        double percentage = total / 5.0;
        String grade;
        
        if(percentage >= 90){
            grade = "A+";
        } else if(percentage >= 80){
            grade = "A";
        } else if(percentage >= 70){
            grade = "B";
        } else if(percentage >= 60){
            grade = "C+";
        } else if(percentage >= 50){
            grade = "C";
        } else{
            grade = "Fail";
        }
        
        System.out.println("____________••••••••••Smart Student••••••••••____________");
        System.out.println("Student name is = " + name);
        System.out.println("Student RollNO IS = " + rollNo);
        System.out.println("Studen class is = " + ClassName);
        System.out.println("_______•••••••Student Marks In Subjects•••••••________");
        System.out.println("1.Subject = " + subj1);
        System.out.println("2.Subject = " + subj2);
        System.out.println("3.Subject = " + subj3);
        System.out.println("4.Subject = " + subj4);
        System.out.println("5.Subject = " + subj5);
        System.out.println("Totla Marks = " + total);
        System.out.println("Percentage is =" + percentage);
        System.out.println("Grade is =" + grade);
        
        int choice;
        do {
            System.out.println("_______•••••••UTILITY MENU•••••••_______");
            System.out.println("1.Calculator");
            System.out.println("2.Even/Odd Checker");
            System.out.println("3.Prime Checker");
            System.out.println("4.Exit");
            
            System.out.println("Enter your Choice :");
            choice = sc.nextInt();
            
            switch(choice){
                case 1: 
                    int calChoice;
                    do {
                        System.out.print("Enter a Number.1 :- ");
                        int num1 = sc.nextInt();
                        System.out.print("Enter a Number.2 :- ");
                        int num2 = sc.nextInt();
                        
                        System.out.println("________••••••••Calculator Menu••••••••________");
                        System.out.println("1.Addition");
                        System.out.println("2.Subtraction");
                        System.out.println("3.Multiplication");
                        System.out.println("4.Exit");
                        
                        System.out.println("Enter your Choice :- ");
                        calChoice = sc.nextInt();
                        
                        switch(calChoice){
                            case 1:
                                System.out.println("The Addition  is = " + (num1 + num2));
                                break;
                            case 2:
                                System.out.println("The Subtraction is = " + (num1 - num2));
                                break;
                            case 3:
                                System.out.println("The Multiplication  is = " + (num1 * num2));
                                break;
                            case 4:
                                System.out.println("Exiring Program");
                                break;
                            default:
                                System.out.println("Invalid Choice");
                        }
                    } while(calChoice != 4);
                    break;
                
                case 2:
                    int evenNum;
                    do {
                        System.out.println("_______••••••Even Odd Checker•••••••_______");
                        System.out.print("Enter a Number :");
                        evenNum = sc.nextInt();
                        
                        if(evenNum == 0) break;
                        
                        if(evenNum % 2 == 0){
                            System.out.println(evenNum + " is Even");
                        } else {
                            System.out.println(evenNum + " is Odd");
                        }
                    } while(evenNum != 0);
                    break;
                
                case 3:
                    int primNum;
                    System.out.println("_____••••••Prime Checker•••••••______");
                    do {
                        System.out.println("Enter a number ");
                        primNum = sc.nextInt();
                        
                        if(primNum == 0) break;
                        
                        boolean isPrime = true;
                        if(primNum <= 1){
                            isPrime = false;
                        } else {
                            for(int i = 2; i <= primNum / 2; i++){
                                if(primNum % i == 0){
                                    isPrime = false;
                                    break;
                                }
                            }
                        }
                        
                        if(isPrime){
                            System.out.println(primNum + " is Number Prime ");
                        } else {
                            System.out.println(primNum + " is Number  not Prime");
                        }
                    } while(primNum != 0);
                    break;
                
                case 4:
                    System.out.println("Exitng Program ");
                    break;
                
                default:
                    System.out.println("You Entered Invalid choice");
            }
        } while(choice != 4);
        
        sc.close();
    }
}