class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean [] visited = new boolean[26];
        int count =0;
        
        for(int i =0;i<sentence.length();i++){

            if(sentence.charAt(i)>='a'&& sentence.charAt(i)<='z'){
                int index = sentence.charAt(i)-'a';

                if(!visited[index]){
                    visited[index] = true;
                    count++;
                }
            }
        }

        if(count ==26){
            return true;
        }else{
            return false;
        }
    }
}