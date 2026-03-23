package com.interview.iris;

public class Main {

    public static String multiplication(String str1,String str2){

        String result="";

        for(int i=str2.length()-1;i>=0;i--){
            int sum=0;
            int mul=0;
            int carry=0;
            StringBuilder sb1=new StringBuilder();
            StringBuilder sb2=new StringBuilder();
            for (int j=str1.length()-1;j>=0;j--){
                int a= (int) str1.charAt(j)-'0';
                int b= (int) str2.charAt(i)-'0';
                mul=a*b;
                sb1.append((mul+carry)%10);
                carry=(carry+mul)%10;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String str1="123";
        String str2="14";
        String res=multiplication(str1,str2);
        System.out.println(res);

    }
}
