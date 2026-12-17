import java.util.*;

class Solution {
    public int trap(int[] height) {
        int[] lM=new int[height.length];
         lM[0]=height[0];
        for(int i=1;i<=height.length-1;i++){
            lM[i]=Math.max(lM[i-1],height[i]);
            }
        int[] rM=new int[height.length];
         rM[height.length-1]=height[height.length-1];
        for(int i=height.length-2;i>=0;i--){
             rM[i]=Math.max(rM[i+1],height[i]);    
        }
        int trapped=0;
        for(int i=0;i<=height.length-1;i++){
            int wt=Math.min(lM[i],rM[i]);
             trapped+=(wt-height[i]);
        }
        return trapped;
    } 
}