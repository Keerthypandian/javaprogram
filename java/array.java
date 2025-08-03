public class array{ 
    public static void main(String args []){
      int[] arr1={10,20,30,40};
      int[] arr2={50,60,70,80};
      int[] arr = new int[arr1.length+arr2.length];
      for(int i=0;i<arr1.length;i++){
        arr[i]=arr1[i];
      }
      for(int i=0;i<arr2.length;i++){
        arr[arr1.length+i]=arr2[i];
      }
      for(int num:arr){
        System.out.println(num);

      }
    }
} 