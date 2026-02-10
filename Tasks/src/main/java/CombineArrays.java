import java.util.Arrays;

public class CombineArrays {
    public static void main(String[] args){
        int[] arr1 = {1,2,3,4};
        int[] arr2 = {5,6,7,8};
        int a1 = arr1.length;
        int b1 = arr2.length;
        int c1 = a1+b1;
        int[] c = new int[c1];
        for(int i=0; i < a1; i = i+1 ){
            c[i] = arr1[i];
        }
        for(int i=0;i < b1; i = i+1 ){
            c[a1 + i] = arr2[i];
        }
        System.out.println(Arrays.toString(c));
    }
}
