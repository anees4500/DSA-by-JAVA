class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int l = 0;

        int ans = 0;

        int[] freq = new int[256];

        for(int r = 0; r<n; r++){
            
            freq[s.charAt(r)]++;

            while( l<r && freq[s.charAt(r)]>1){
                
                freq[s.charAt(l)]--;
                l++;
            }

            if(ans<r - l +1){
                ans = r - l +1;
            }
        }

        return ans;

    }
}