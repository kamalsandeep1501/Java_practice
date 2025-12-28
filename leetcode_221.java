public  class leetcode_221{
    public static void main(String[] args) {
        char [][] matrix = {{'0','1'},{'1','0'}};

        int rows=matrix.length;
        int cols=matrix[0].length;
        int max=0;
        for(int i=0;i<rows-1;i++){
            for(int j=0;j<cols-1;j++){
                int sum=(matrix[i][j]-'0')+(matrix[i][j+1]-'0')+(matrix[i+1][j]-'0')+(matrix[i+1][j+1]-'0');
            
              System.out.println(sum);
            }
        }
    

    }
}