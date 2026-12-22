class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftMax=0, rightMax=0;
        int currentIndexWater=0;
        int[] prefixMax = new int[n];
        int[] suffixMax= new int [n];

        for(int i=0; i<n; i++){
            leftMax= Math.max(leftMax,height[i]);
            prefixMax[i]=leftMax;
        }
        for(int i=n-1;i>=0; i--){
            rightMax= Math.max(rightMax,height[i]);
            suffixMax[i]=rightMax;
        }

        for(int i=0; i<n; i++){
            currentIndexWater += Math.min(prefixMax[i], suffixMax[i])-height[i];
        }

        return currentIndexWater;

    }
}