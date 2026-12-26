class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans =  new ArrayList<>();
        char[][] board = new char[n][n];
            
            for(int i=0;i<n;i++){
               Arrays.fill(board[i],'.');
            }
          placeQuene(board,0,n,ans);
        return ans;
    }
  
void placeQuene(char board[][],int row,int n,List<List<String>> ans){

        if(row == n){
            List<String> result = new ArrayList<>();
            for(int i=0;i<n;i++){
                result.add(new String(board[i]));
            }
            ans.add(result);
            return;
         }  
         for(int col =0;col<n;col++){
            if(isSafe(board,row,col,n)){
            board[row][col] = 'Q';
            placeQuene(board,row+1,n,ans);
            board[row][col] = '.';
            }
         }

}
  
      boolean isSafe(char[][] board ,int row,int col,int n){
        
         for(int i=0;i<row;i++){
            if(board[i][col]=='Q'){
                return false;
            }
         }

         for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
         }

         for(int i=row-1,j=col+1;i>=0 &&j<n;i--,j++){
             if(board[i][j]=='Q'){
                return false;
            }
         }
   return true;
     }

}