//sum of array 

// public class lec1{
//     public static void main(String []args){
//         int sum = 0;
//         int []a = {1,2,3,4,5}; //array of your choice
//         for(int i=0; i<a.length; i++){
//             sum += a[i];
//         }
//         System.out.println(sum);
//     }
// }


//two sum equal problem

public class lec1{
    public static Boolean isTwoSumEqual(int []a, int target){
        for(int i=0; i<a.length-1; i++){
            for(int j=i+1; j<a.length; j++){
                if(a[i] + a[j] == target)
                return true;
            }
        }
        return false;
    }
    public static void main(String []args){
        int []a = {1,2,3,4,5};
        int target = 2;
        System.out.println("are there 2 elements such that sum of both is equal to "+target+"? "+isTwoSumEqual(a, target));
    }
}