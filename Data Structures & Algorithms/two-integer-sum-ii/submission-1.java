class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int k = 0;
        int m = numbers.length -1;


       while(k<m){
             if ((numbers[k] + numbers[m]) == target){
                return new int[]{k+1, m+1};
            }
             if ((numbers[k] + numbers[m])> target){
                m--;
            } else if (numbers[k] + numbers[m]<target){
                k++;
            }
       }
       return new int[]{};

    }
}
