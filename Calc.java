import java.util.Scanner;
public class Calc{
    public static void main(String[]args){
     Scanner sc= new Scanner(System.in);
        System.out.println("enter number of subjects u have");
        int n=sc.nextInt();
        double sum =0;
        double sgpa;
        int soc=0;
        
        for(int i=0;i<n;i++){
            System.out.println("enter the marks of the subject:");
            int marks=sc.nextInt();
            System.out.println("enter the number of credit the subject have:");
            int credit =sc.nextInt();
            
            if(marks<=100 && marks>=90){
                sum+=credit*10;
            }
            if(marks<=89 && marks>=80){
                sum+=credit*9;
            }
            if(marks<=79 && marks>=70){
                sum+=credit*8;
            }
            if(marks<=69 && marks>=60){
                sum+=credit*7;
            } 
            if(marks<=59 && marks>=50){
                sum+=credit*6;
            }
            if(marks<=49 && marks>=40){
                sum+=credit*5;
            }
            if(marks<40){
                sum+=credit*0;
            }
            
            soc+=credit;
        }
        sgpa =sum/soc;
        System.out.println("your sgpa score is "+ sgpa);
         
    
        
       
    }
}


    

