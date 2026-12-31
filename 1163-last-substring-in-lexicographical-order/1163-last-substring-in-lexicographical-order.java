class Solution {
    public String lastSubstring(String s) {
        int n=s.length();
        int i=0;
        int j=1;
        int k=0;
        while(j+k<n){
            int diff= s.charAt(i+k)-s.charAt(j+k);
            if(diff==0){
                k++;
            }else if(diff<0){
                i=i+k+1;
                k=0;
                if(i>=j){
                    j=i+1;
                }
            }else{
                j=j+k+1;
                k=0;
            }
        }
        return s.substring(i);
    }
}