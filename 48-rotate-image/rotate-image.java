class Solution 
{
    public void rotate(int[][] matrix) 
    {
        //i=row j=col
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=i+1;j<matrix.length;j++)
            {
                int temp= matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }

        }
        //hnjiiii ror ko reverse kar rhe hhhh isliye i hi use kiya h
        for(int i=0;i<matrix.length;i++)
        {
        int left=0;//left right loop ke andr isliye h kyuki har row ke liye update hona chahiye
        int right=matrix.length-1;
        while(left<right)
            {
            int temp=matrix[i][left];
            matrix[i][left]=matrix[i][right];
            matrix[i][right]=temp;

            left++;
            right--;
            }
        }
             
    }
}