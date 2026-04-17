package com.sai.maven;

public class LeftShift {
    public static void main(String [] args) {
        int sai[]={1,2,3,4,5};
        if(sai==null||sai.length==0){
            System.out.println("Array is null or Empty");

            return;
        }
        int k=7;
        if(k==0||k<0){
            System.out.println("No shifts are performed");
           return;
        }
        if (k>sai.length){
            k=k% sai.length;

        }

        while(k>=1){
            int j = 0;
            int temp = sai[j];
            for (int i = 1; i < sai.length; i++) {
                sai[j] = sai[i];
                j++;
            }
            sai[j] = temp;
            k--;
        }
        for(int Shift:sai){
            System.out.print(Shift+" ");
        }

    }
}
