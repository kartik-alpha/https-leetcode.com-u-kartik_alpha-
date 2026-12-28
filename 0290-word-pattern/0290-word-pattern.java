class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");

        if(pattern.length() != words.length) {
            return false;
        }

        Map<Character,String> chartoword = new HashMap<>();
        Map<String,Character> wordtochar = new HashMap<>();

        for(int i = 0;i<pattern.length();i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if(chartoword.containsKey(c) && !chartoword.get(c).equals(w)) {
                return false;
            }
            if(wordtochar.containsKey(w) && wordtochar.get(w) != c) {
                return false;


            }

             chartoword.put(c, w);
            wordtochar.put(w, c);

        }

        return true;
        
    }
}