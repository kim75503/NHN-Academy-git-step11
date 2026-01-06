package com.nhnacademy.practice_problems_14;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.nhnacademy.Todo;

//문제 14: 마감일이 지났고 미완료인 TODO를 조회하는 메서드를 작성하세요.


public class Main {
public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        //todoList.add(new Todo("java study", 3,true,2,3));
        //todoList.add(new Todo("spring", 3,true,2,3));
        todoList.add(new Todo("stream practice", 2,false, LocalDate.of(2026, 1, 4)));
        todoList.add(new Todo("runnig", 1,true, LocalDate.of(2026, 1, 5)));
        todoList.add(new Todo("java home work", 3,false, LocalDate.of(2026, 1, 6)));


        Main m = new Main();
        System.out.println("=== 연체 + 미완료 TODO (Stream) ===");

        for (Todo t : m.getOverdueStream()) {
            System.out.println(t);
        }

    }


    public List<Todo> getOverdueStream() {
    LocalDate today = LocalDate.now();

    return todoList.stream()
        .filter(todo -> todo.getDueDate().isBefore(today))
        .filter(todo -> !todo.isDone())
        .collect(Collectors.toList());
}
}
