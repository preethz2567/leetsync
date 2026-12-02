class Solution {
    public int romanToInt(String s) {

        int ans = 0;
        for(int i=0 ;i<s.length() ; i++){

            char curr = s.charAt(i);

            if(i+1 < s.length() && value(curr)< value(s.charAt(i+1)))
                ans = ans-value(curr);
            else ans += value(curr);
        }
        return ans;
        
    }

    public int value(char ch){

        int val;
        switch(ch){
            
            case 'I' : return 1;
            case 'V' : return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
        }
        return 1000;
    }
}

