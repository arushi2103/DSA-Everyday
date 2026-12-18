class Solution {
    public int findWinningPlayer(int[] skills, int k) {
        if(k == 1 ) return skills[0] > skills[1] ? 0 : 1;

        int start = 0;
        int end = start + 1;
        int size = 0;

        while(start != end){
            if(skills[start] > skills[end]){
                size++;
                if(size == k) return start;
            }
            else{
                size = 1;
                start = end;
                // if(size == k) return end;
            }
            end = end + 1 == skills.length ? 0 : end + 1;
            if(start == end) return start;
        }

        return -1;
    }
}