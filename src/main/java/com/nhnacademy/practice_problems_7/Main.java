package com.nhnacademy.practice_problems_7;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
연습: 완료 여부 필터링
문제 8: 완료/미완료 필터링 메서드를 완성하세요.

public List<Todo> filterByDone(boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: todo의 완료 여부를 확인하는 메서드를 호출하세요
        if (todo.?() == done) {
            result.add(todo);
        }
    }

    return result;
}
 */
public class Main {
public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,false, LocalDate.of(2026, 1, 6)));
        todoList.add(new Todo("stream practice", 2,false, LocalDate.of(2026, 1, 4)));
        todoList.add(new Todo("runnig", 1,true, LocalDate.of(2026, 1, 5)));
        todoList.add(new Todo("java home work", 3,false, LocalDate.of(2026, 1, 6)));

        Main m = new Main();

        for(Todo t : m.filterByDone(true)){
            System.out.println(t);
        }
    }
    public List<Todo> filterByDone(boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: todo의 완료 여부를 확인하는 메서드를 호출하세요
        if (todo.isDone() == done) {
            result.add(todo);
        }
    }

    return result;
}
}
