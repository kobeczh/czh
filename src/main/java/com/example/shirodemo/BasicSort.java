package com.example.shirodemo;


import java.util.ArrayList;
import java.util.Arrays;

public class BasicSort {

    private static final  int[] array = {364,234,12,45,67,89,123,456,789};

    private static final int[] finalArray = {};

    public static void main(String[] args) {
        int[] sort = sort2(array);
        System.out.println(Arrays.toString(sort));
    }


    private static int[] sort(int[] array){

        //1、找出最大值
        int max = 0;
        for (int temp : array) {
            if (temp > max) {
                max = temp;
            }
        }
        //2、计算最大值的位数
        int maxLength = 0;
        while (max > 0) {
            max = max / 10;
            maxLength++;
        }
        //3、定义数组，用来计算位数的排序
        ArrayList<ArrayList<Integer>> bucket = new ArrayList<>();
        for(int i = 0; i < 10; i++){
            bucket.add(new ArrayList<>());
        }
        //怎么拿到个位数、十位数、百位数
        int mod = 10;
        int div = 1;
        //4、根据位数，进行排序
        for (int i =0; i <maxLength;i++,mod*=10,div*=10){
            for (int j = 0; j < array.length; j++) {
                int num = array[j] % mod / div;
                ArrayList<Integer> list = bucket.get(num);
                list.add(array[j]);
            }
            //5、将桶中的数据，放到原数组中
            int index = 0;
            for (int j = 0; j < bucket.size(); j++) {
                ArrayList<Integer> list = bucket.get(j);
                for (int k = 0; k < list.size(); k++) {
                    array[index++] = list.get(k);
                }
                bucket.get(j).clear();
            }
        }

        return array;
    }


    private static int[] sort2(int[] array){
        int[] arr= array;
        int temp ;
        for (int i = 1; i < arr.length; i++) {
            for (int j = i; j >=1; j--) {
                if (arr[j] < arr[j - 1]) {
                     temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }else {
                    break;
                }
            }
        }
        return arr;


    }
}
