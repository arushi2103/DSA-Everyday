class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1, max = 0;
        for(int pile :piles) max = Math.max(max, pile);
        
        int answer=max;
        while(min <= max){
            int mid = min + (max-min) / 2 ;
            
            if(canKokoEat(piles,mid,h) <= h){
                answer = mid;
                max= mid-1;
            }else{
                min = mid + 1;
            }
        }
        
       return answer;
    }
   
   private static long canKokoEat(int[] piles, int capacity, int timeLimit){
        long hours = 0;
        for(int pile :piles ) hours += (pile % capacity == 0) ? pile / capacity : (pile / capacity) + 1;
        return hours;
   }
}