class Solution {
    public int titleToNumber(String col) {

        int pow = 0;
        int total = 0;

        for(int i=col.length()-1 ; i>=0 ;i--){
            total += (col.charAt(i)-'A'+1) * (Math.pow(26,pow++));
        }
        return total;
        
    }
}