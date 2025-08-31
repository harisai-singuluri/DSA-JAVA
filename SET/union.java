
package SET;
import java.util.*;

public class union {
    public static void main(String[] args){
      int[] arr1 = {1,2,2,3,5,6,8};
      int[] arr2 = {3,4,5,6,6,8};
      List<Integer> unionlist = new ArrayList<>();
      for(int nums: arr1){
         if(!unionlist.contains(nums)){
            unionlist.add(nums);
         }
      }
      for(int nums1: arr2){
        if(!unionlist.contains(nums1)){
            unionlist.add(nums1);
        }
      }
      System.out.println("Union (Brute Force Fixed): " + unionlist);
    }
}