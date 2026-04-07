import java.util.*;
public class Pair2 {
    public static boolean pairsum(ArrayList<Integer> list , int target){
        int Bp = -1;//Breaking Point where Condition break
        for(int i =0 ; i< list.size(); i++){//To find breaking point, for use in Finding smallest and largest element in list
            if(list.get(i) > list.get(i+1)){
                Bp = i;
                break;//to exit from loop

            }
        }
        int n = list.size();
        int rp = Bp;//Largest element
        int lp = Bp + 1;//Smallest element
        while(lp != rp){
            if(list.get(lp) + list.get(rp) == target){
                return true;
            }
            else if(list.get(lp) + list.get(rp) < target){
                lp =(lp+1)%n;
            }
            else{
                rp = (n + rp-1)%n;
            }
        }
         return false;
}

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target = 100;
        System.out.println(pairsum(list,target));

        
    }
}
