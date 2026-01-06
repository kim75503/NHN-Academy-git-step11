package com.nhnacademy.practice_problems_5;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
연습: 마감일 범위 검색
문제 5: 오늘 마감인 TODO를 조회하는 메서드를 완성하세요.

public List<Todo> getDueToday() {
    // TODO: 오늘 날짜를 가져오세요
    LocalDate today = LocalDate.?();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 마감일이 오늘과 같은지 비교하세요
        if (todo.getDueDate().?(today)) {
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

        for (Todo t : m.getDueToday()){
            System.out.println(t);
        }
        

    }

    public List<Todo> getDueToday() {
    // TODO: 오늘 날짜를 가져오세요
    LocalDate today = LocalDate.now();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 마감일이 오늘과 같은지 비교하세요
        if (todo.getDueDate().isEqual(today)) {
            result.add(todo);
        }
    }

    return result;
}
}
