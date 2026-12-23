import java.util.*;
public class MaxProfitKadanes {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);;
       int n=sc.nextInt();
       int[] profits=new int[n];
       for(int i=0;i<n;i++){
           profits[i]=sc.nextInt();
       }

       int currSum=profits[0];
       int maxSum=profits[0];
       for(int i=1;i<n;i++){
        currSum=Math.max(profits[i],currSum+profits[i]);
        maxSum=Math.max(maxSum,currSum);
       }
       System.out.println("Maximum Profit: " + maxSum);
    }
}
