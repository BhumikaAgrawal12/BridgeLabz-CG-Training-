public class setMatrixZeroes {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 0, 6},
            {7, 8, 9}
        };
        int m=matrix.length;
        int n=matrix[0].length;
        boolean firstRow_zero=false;
        boolean firstCol_zero=false;
        for(int i=0;i<m;i++){
           if(matrix[i][0]==0){
            firstCol_zero=true;
           }
        }
        for(int i=0;i<n;i++){
           if(matrix[0][i]==0){
            firstRow_zero=true;
           }
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                    matrix[0][j]=0;
                    matrix[i][0]=0;
                }
            }
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }
        if(firstCol_zero){
            for(int i=0;i<m;i++){
                matrix[i][0]=0;
            }
        }
        if(firstRow_zero){
            for(int i=0;i<n;i++){
                matrix[0][i]=0;
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}