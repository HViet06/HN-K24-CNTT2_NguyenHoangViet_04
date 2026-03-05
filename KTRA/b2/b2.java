package KTRA.b2;

import java.util.*;

public class b2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Integer> map = new HashMap<>();
        System.out.print("Nhap so luong");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(map.containsKey(x)){
                map.put(x, map.get(x)+1);
            }else{
                map.put(x, 1);
            }
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);
        int maxKey=list.get(0);
        int maxValue =map.get(maxKey);
        for(int i = 0;i<list.size(); i++){
            int key=list.get(i);
            int value=map.get(key);
            System.out.println(key + " xuat hien: " + value + " lan");
            if(value>maxValue){
                maxValue=value;
                maxKey=key;
            }
        }
        System.out.println("so xuat hien nhieu nhat: " + maxKey + " (" + maxValue + " lan)");
    }
}