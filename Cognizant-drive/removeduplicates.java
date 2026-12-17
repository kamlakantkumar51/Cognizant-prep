import java.util.*;
class removeduplicates{
    public static void main(String args[]){
        int arr[] =  {4, 2, 4, 5, 2, 9};
        Set<Integer> set = new HashSet<>();

        for(int i=0;i<arr.length;i++){
            set.add(i);
        }
        System.out.println(set);
    }
}