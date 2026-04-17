package com.sai.maven;



public class LeftShiOptimal {
    public static void reverse(int sai[],int start,int end){
        while (start<end){
            int temp=sai[start];
            sai[start]=sai[end];
            sai[end]=temp;
            start++;
            end--;

        }
    }
    public static void main(String[] args) {
       int sai[]={1,2,3,4,5};
      int k=3;
      int n=sai.length;
      reverse(sai,0,k-1);
      reverse(sai,k,n-1);
        reverse(sai,0,n-1);
        for (int result:sai){
            System.out.print(result+" ");
        }

    }
}
