package com.study.project.learning;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class DataStructures {

    public static void main(String[] args) {

//        Stack<String> stack  = new Stack<>();
//
//        stack.push("kesav");
//        stack.push("sasi");
//        stack.push("sankar");
//        stack.push("gokel");
//
//        System.out.println(stack.peek());
//        System.out.println(stack.pop());


        Map<String, Integer> map = new HashMap<>();

        map.put("aaaa", 34);
        map.put("ffff", 54);
        map.put("yyyy", 12);
        map.put("gggg", 67);
        map.put("mmmm", 1);
        map.put("cccc", 99);

        System.out.println(map);

        Map<String, Integer> maps = new TreeMap<>(map);

        System.out.println(maps);

    }
}
