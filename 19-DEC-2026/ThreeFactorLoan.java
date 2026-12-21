import java.util.*;
public class ThreeFactorLoan{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter credit score(0-900): ");
        int creditScore=sc.nextInt();

        System.out.println("Enter annual income: ");
        double annInc=sc.nextDouble();

        System.out.println("Enter monthly debt to inc ratio: ");
        double debtRatio=sc.nextDouble();

        String decision;

        if(creditScore<600){
            decision="Rejected";
        }
        else if(creditScore>=750 && debtRatio<=40){
            decision="Approved (Prime 9.0%)";
        }
        else if(creditScore>=600 && creditScore<750 && debtRatio<=35 && annInc>=40000){
            decision="Approved (Standard 11.5%)";
        }
        else{
            decision="Manual review";
        }

        System.out.println("Decision: " + decision);

        sc.close();
    }
}