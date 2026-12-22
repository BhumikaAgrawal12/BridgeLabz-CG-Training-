import java.util.*;
public class SpiralClockwiseWarehouse {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of 3x3 matrix:");
        int[][] mat=new int[3][3];   
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        int[] ans=new int[3*3];
        int ptr=0;
        int top=0;
        int bottom=2;
        int left=0;
        int right=2;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                ans[ptr++]=mat[top][i];
            }
            top++;
            for(int i=top;i<=bottom;i++){
                ans[ptr++]=mat[i][right];
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    ans[ptr++]=mat[bottom][i];
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    ans[ptr++]=mat[i][left];
                }
                left++;
            }
        }
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}
