package com.nhnacademy.practice_problems_3;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Category;
import com.nhnacademy.Todo;

/*
연습: Category 필터링
문제 3: 구분(Category)별로 TODO를 필터링하는 메서드를 완성하세요.

public List<Todo> filterByCategory(Category category) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: enum 비교 연산자를 사용하세요
        if (todo.getCategory() ? category) {
            result.add(todo);
        }
    }

    return result;
}
 */
public class Main {
    public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,false, 2,2));
        todoList.add(new Todo("stream practice", 2,false, 3,1));
        todoList.add(new Todo("runnig", 1,true, 1,1));
        todoList.add(new Todo("java home work", 3,false, 2,3));

        Main m = new Main();

        for(Todo todo : m.filterByCategory(Category.STUDY)){
            System.out.println(todo);

        }

        

    }

    public List<Todo> filterByCategory(Category category) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: enum 비교 연산자를 사용하세요
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }

    return result;
}
}
