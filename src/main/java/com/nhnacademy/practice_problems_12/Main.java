package com.nhnacademy.practice_problems_12;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
문제 12: Stream으로 완료된 TODO 개수를 세는 코드를 완성하세요.

long completedCount = todoList.stream()
    // TODO: 완료된 항목만 필터링하세요
    .filter(todo -> todo.?())
    // TODO: 개수를 세는 메서드를 호출하세요
    .?();
정답 보기
 */
public class Main {

public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,true,2,3));
        todoList.add(new Todo("spring", 3,true,2,3));
        todoList.add(new Todo("stream practice", 2,false, LocalDate.of(2026, 1, 4)));
        todoList.add(new Todo("runnig", 1,true, LocalDate.of(2026, 1, 5)));
        todoList.add(new Todo("java home work", 3,false, LocalDate.of(2026, 1, 6)));

        long completedCount = todoList.stream()
    // TODO: 완료된 항목만 필터링하세요
         .filter(todo -> todo.isDone())
    // TODO: 개수를 세는 메서드를 호출하세요
            .count();

            System.out.println(completedCount);
    }
    
}
