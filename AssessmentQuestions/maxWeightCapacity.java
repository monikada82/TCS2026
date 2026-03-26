package AssessmentQuestions;

import java.util.Arrays;
import java.util.Scanner;

public class maxWeightCapacity {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int w=sc.nextInt();
        int res = maximum(n,arr,w);
        System.out.print(res);
    }
    private static int maximum(int n,int[]arr,int w){

        Arrays.sort(arr);
       int left=0,right=n-1;
       int count=0;
       while(left<=right){
           if(arr[left]+arr[right]<=w){
               right--;
               left++;
           }else{
               right--;
           }
           count++;
       }
       return count;
    }
}
