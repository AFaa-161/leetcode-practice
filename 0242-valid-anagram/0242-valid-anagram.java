class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()==t.length()){
            char[] sa=s.toCharArray();
            char[] ta=t.toCharArray();
            Arrays.sort(sa);
            Arrays.sort(ta);
            boolean result =Arrays.equals(sa,ta);
            return result;
        }else{
            return false;
        }
    }
}