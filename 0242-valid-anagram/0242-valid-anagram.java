class Solution {
    public boolean isAnagram(String a, String b) {
        HashMap<Character,Integer> map1=new HashMap<>();
        //HashMap<Integer,Integer> map2=new HashMap<>();
        for(int i=0;i<b.length();i++){
            char ch=b.charAt(i);
            if(map1.containsKey(ch)){
                int f=map1.get(ch);
                map1.put(ch,f+1);
            }
            else
            map1.put(ch,1);
        }
        boolean flag=true;
        for(int i=0;i<a.length();i++){
            char ch=a.charAt(i);
            if(map1.containsKey(ch)){
                int f=map1.get(ch);
                map1.put(ch,f-1);
            }
            else flag=false;
        }
        for(char ch:map1.keySet()){
            if(map1.get(ch)!=0) return false;
        }
        return flag;
    }
}