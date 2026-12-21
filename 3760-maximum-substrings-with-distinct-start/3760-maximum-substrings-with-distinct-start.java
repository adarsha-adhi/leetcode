class Solution {
    public int maxDistinct(String s) {
        Set <Character> count = new HashSet<> ();

        for(char c :s.toCharArray()){
            count.add(c);
        }
        return count.size();
    }
}