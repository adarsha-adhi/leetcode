class Solution {
    public String reverseWords(String s) {
        String [] dup = s.split(" ");
        
        for(int i =0; i<dup.length;i++){
            String temp = dup[i];
            StringBuilder reversedWord = new StringBuilder();

            for(int j =temp.length()-1;j>=0;j--){
                reversedWord.append(temp.charAt(j));
            }

            dup[i] = reversedWord.toString();
            
        }

        return String.join(" ",dup);
    }
}