class Solution {
    public int countSeniors(String[] details) {
        int count = 0;

        for(String s : details){
            //bas 11th 12th char check kr lo
            char tens = s.charAt(11);
            char ones = s.charAt(12);

            //6 se bada ho number , to aage dekho ki agar 6 hai or ones me 0 se bada hai to count++ kro
            if(tens > '6' || (tens == '6' && ones > '0')){
                count++;
            }
        }
        return count;
    }
}