class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length -1;
        int maxWater = 0;

        while(left<right){
            
            // Dono lines ki minimum height find karo
            int minHeight = Math.min(height[left], height[right]);

            // Width * minimum height se area calculate karo
            int area = (right - left) * minHeight;

            // Maximum area update karo
            maxWater = Math.max(maxWater, area);

            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxWater;
    }
}
