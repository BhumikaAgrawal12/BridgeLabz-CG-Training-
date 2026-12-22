import java.util.*;
public class TerrainMapSaddle {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=3;
    int[][] mat=new int[n][n];
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            mat[i][j]=sc.nextInt();
        }
    }
    boolean get=false;
        for(int i=0;i<n;i++){
            int rowMin=mat[i][0];
            int colInd=0;
            for(int j=1;j<n;j++){
                if(mat[i][j]<rowMin){
                    colInd=j;
                }
            }

        

            boolean isColMax=true;
            for(int k=0;k<n;k++){
                if(mat[k][colInd]>rowMin){
                    isColMax=false;
                    break;
                }
            }
            if(isColMax){
                System.out.println("Saddle point is "+rowMin);
                get=true;
                break;
            }
        }
        if(!get){
            System.out.println("No saddle point");
        }
    }

    

}
