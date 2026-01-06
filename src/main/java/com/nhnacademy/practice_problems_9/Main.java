package com.nhnacademy.practice_problems_9;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
문제 9: 완료율을 계산하는 메서드를 완성하세요.

public double getCompletionRate() {
    // TODO: 리스트가 비어있는지 확인하세요
    if (todoList.?()) {
        return 0.0;
    }

    // TODO: 완료된 항목의 개수를 구하세요
    int completed = filterByDone(true).?();
    // TODO: 전체 리스트 개수로 나누어 완료율 계산
    return (double) completed / todoList.?() * 100;
}

 */

public class Main{
    public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,true,2,3));
        todoList.add(new Todo("spring", 3,true,2,3));
        todoList.add(new Todo("stream practice", 2,false, LocalDate.of(2026, 1, 4)));
        todoList.add(new Todo("runnig", 1,true, LocalDate.of(2026, 1, 5)));
        todoList.add(new Todo("java home work", 3,false, LocalDate.of(2026, 1, 6)));

        Main m = new Main();

        

            System.out.println(m.getCompletionRate());
    }

    public double getCompletionRate() {
    // TODO: 리스트가 비어있는지 확인하세요
    if (todoList.isEmpty()) {
        return 0.0;
    }

    // TODO: 완료된 항목의 개수를 구하세요
    int completed = filterByDone(true).size();
    // TODO: 전체 리스트 개수로 나누어 완료율 계산
    return (double) completed / todoList.size() * 100;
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