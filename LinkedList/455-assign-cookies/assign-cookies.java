import java.util.Arrays;
class Solution {
    public int findContentChildren(int[] a, int[] c) {
        int count = 0;
        Arrays.sort(a);
        Arrays.sort(c);
        
        int i = 0, j = 0;

        while(i < a.length && j < c.length){
            if(a[i] <= c[j]){
                count++;
                i++;
            }
            j++;
        }
        return count;
    }
}