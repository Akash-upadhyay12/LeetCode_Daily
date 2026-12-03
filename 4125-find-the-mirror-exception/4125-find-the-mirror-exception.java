class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        for(int x : set){
           // int c = 0;
            int sum = 0;
            int z = x;
            while(x > 0){
                int temp = x % 10;
                sum = sum * 10 + temp;
                x /= 10;
            }
            if(!set.contains(sum)){
                return z;
            }
        }
        return -1;
    }
}