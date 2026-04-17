package com.sai.maven;

public class MIssingNum {
    public static void main(String [] args) {
        int sai[]={0,1,2,3,5};
        int sum=0;
        for (int i=0;i< sai.length;i++){
                sum+=sai[i];

        }
       int n= sai.length;
        int sumOf_n_natural_num = n * (n + 1) / 2;
        int num=sumOf_n_natural_num-sum;
        System.out.println(num);
    }
}
