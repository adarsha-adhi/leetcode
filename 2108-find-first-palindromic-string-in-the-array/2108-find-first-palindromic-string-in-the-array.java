class Solution {
    public String firstPalindrome(String[] words) {
        for(int i =0; i<words.length;i++){
            String ans = words[i];
            String reversed = new StringBuilder(ans).reverse().toString();
            if(ans.equals(reversed)){
                return ans;
            }
        }return "";
    }
}