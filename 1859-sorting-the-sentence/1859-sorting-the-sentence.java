class Solution {
    public String sortSentence(String s) {
        String [] words = s.split(" ");
        String [] answer = new String[words.length];

        for(String word : words){
            char last = word.charAt(word.length()-1);
            int index = last-'1';
            answer[index] = word.substring(0,word.length()-1);

        }

        return String.join(" ",answer);
    }
}