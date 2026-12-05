import java.util.Arrays;
class Solution {
    public int findContentChildren(int[] a, int[] c) {
        int count = 0;
        Arrays.sort(a);
        Arrays.sort(c);
        int j = 0;
        for(int i = 0; i < a.length && j < c.length; i++){
            if(a[i]<= c[j]){
                count++;
                j++;
            }
            else{
                for(int k = ++j; k < c.length; k++){
                    if(a[i]<= c[k]){
                        count++;
                        j = ++k;
                        break;
                    }
                }                
            }
        }

        return count;
        
    }
}