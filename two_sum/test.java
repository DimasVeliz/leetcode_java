package two_sum;

public class test {
    
    public static void main(){
        int[] data= {3,3};
        Solution s = new Solution();
        var answer =s.twoSum(data,6);
        for (int i : answer) {
            System.out.println(i);
        }
    }
}
