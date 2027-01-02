class Solution {

    int[][] dp;
    public boolean isMatch(String s, String p) {
      int n = s.length();
      int m = p.length();

    dp =  new int[n + 1][m + 1];

    for(int[] row : dp) {
        Arrays.fill(row , -1);
    }

    return solve( n - 1 , m - 1 , s , p);
    }

    boolean solve(int i , int j , String s , String p) {

        if( i < 0 && j < 0) {
            return true;
        }

        if(j < 0) {
            return false;

        }

        if(i < 0) {
            for(int k = 0;k <= j ; k++) {
                if(p.charAt(k) != '*') {
                    return false;
                }
            }
            return true;
        }

        if(dp[i][j]  != -1) {
            return dp[i][j] == 1;
        }
        boolean ans;

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            ans = solve(i-1,j-1,s,p);
        }
        else if(p.charAt(j) == '*') {
            boolean empty = solve(i,j-1,s,p);

            boolean take = solve(i-1,j,s,p);

            ans = empty||take;

        }
        else {
            ans = false;
        }

        dp[i][j] = ans ? 1 : 0;

        return ans;
    }
}