package com.interview.abc;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static List<Integer> getConvertedList(int[] arr){
        List<Integer> result=new ArrayList<>();
        if(arr.length==1){
            return null;
        }

        for (int i=0;i<arr.length;i++){
            int value=1;
            for(int j=0;j<arr.length;j++){
               if(i!=j){
                   value=value*arr[j];
               }
            }
            result.add(i,value);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr ={-1,1,0,-3,3};
        List<Integer> res=getConvertedList(arr);
        System.out.println(res);
    }
}
