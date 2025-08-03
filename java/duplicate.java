public class duplicate{
    public static void main(String args []){
        int[] arr1={1,2,3,4,6};
        int target = 6;
        int replacement = 5;
        for(int i=0;i<arr1.length;i++){
            
            if(arr1[i] == target){
               arr1[i] = replacement;
            }
            for(int num : arr1){
                System.out.println(num);
            }
            
        }
    }
} 