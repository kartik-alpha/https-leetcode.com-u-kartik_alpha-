class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] MapS = new int[256];
        int[] MapT = new int[256];

        for(int i = 0;i<s.length();i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);


            if(MapS[charS] != MapT[charT]) {
                return false;
            }


            MapS[charS] = i + 1;
            MapT[charT] = i + 1;
        }
        return true;
    }
}