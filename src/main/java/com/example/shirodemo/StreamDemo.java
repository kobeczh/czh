package com.example.shirodemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {


    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(4);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        System.out.println(list);


        Stream<Integer> distinct = list.stream().distinct();
        List<Integer> collect = distinct.collect(Collectors.toList());
        System.out.println(collect);

        Optional<Integer> reduce = collect.stream().reduce((a, b) -> a + b);
        System.out.println(reduce.get());
    }
}
