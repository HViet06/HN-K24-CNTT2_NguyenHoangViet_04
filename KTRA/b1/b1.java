package KTRA.b1;

import java.util.*;

class Student{
    String name;
    Student(String name){
        this.name = name;
    }
    void displayInfo(){
        System.out.println(name);
    }
}
public class b1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        List<Student> list=new ArrayList<>();
        System.out.print("Nhap so luong sinh vien: ");
        int n =sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.print("nhap ten sinh vien: ");
            String name = sc.nextLine();
            list.add(new Student(name));
        }
        System.out.println("danh sach sinh vien:");
        for(int i=0;i <list.size(); i++){
            list.get(i).displayInfo();
        }
        Student max = list.get(0);
        for(int i = 1; i <list.size();i++){
            if(list.get(i).name.length() > max.name.length()){
                max = list.get(i);
            }
        }
        System.out.println("Sinh vien co ten dai nhat:");
        max.displayInfo();
        for(int i = 0;i<list.size()-1;i++){
            for(int j = i + 1; j<list.size(); j++){
                if(list.get(i).name.compareTo(list.get(j).name)> 0){
                    Student temp=list.get(i);
                    list.set(i,list.get(j));
                    list.set(j, temp);
                }
            }
        }
        System.out.println("Danh sach theo alphabet:");
        for(int i = 0; i < list.size(); i++){
            list.get(i).displayInfo();
        }
    }
}
