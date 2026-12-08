class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = 0;
        
        for(String s : sentences){

            String[] arr = s.split(" "); //string ko array me convert kro 
            //[alice, and, bob, love, leetcode]

            int count = arr.length; //length count karo array ki

            max = Math.max(count, max); //har sentence ki nikal lo
        }
        return max;
    }
}