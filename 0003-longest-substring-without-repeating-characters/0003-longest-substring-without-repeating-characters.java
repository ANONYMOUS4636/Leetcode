class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=1,j=0;
        if(s.length()==0) return 0;
        set.add(s.charAt(0));
        int max=1;
        while(i<s.length()){
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                i++;
            }
            else{
                if(i-j>max)max=i-j;
                set.remove(s.charAt(j));
                while(j<=i && s.charAt(j)!=s.charAt(i)){
                    j++;
                    set.remove(s.charAt(j));
                }
                    set.remove(s.charAt(j));
                    j++;

            }
        }
        if(i-j>max) max=i-j;
        return max;
    }
}