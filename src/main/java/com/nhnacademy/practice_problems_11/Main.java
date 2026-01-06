package com.nhnacademy.practice_problems_11;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.nhnacademy.Category;
import com.nhnacademy.Todo;

/*
연습: Stream API (심화)
문제 11: for문 방식을 Stream 방식으로 변환하세요.

// for문 방식
public List<Todo> filterByCategory_for(Category category) {
    List<Todo> result = new ArrayList<>();
    for (Todo todo : todoList) {
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }
    return result;
}

// Stream 방식으로 변환
public List<Todo> filterByCategory_stream(Category category) {
    // TODO: 리스트를 스트림으로 변환하세요
    return todoList.?()
        // TODO: 조건에 맞는 요소만 필터링하세요
        .?(todo -> todo.getCategory() == category)
        // TODO: 결과를 리스트로 수집하세요
        .?(Collectors.toList());
}
 */
public class Main {

    public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,true,2,3));
        todoList.add(new Todo("spring", 3,true,2,3));
        todoList.add(new Todo("stream practice", 2,false, LocalDate.of(2026, 1, 4)));
        todoList.add(new Todo("runnig", 1,true, LocalDate.of(2026, 1, 5)));
        todoList.add(new Todo("java home work", 3,false, LocalDate.of(2026, 1, 6)));

        Main m = new Main();

        
        for(Todo t : m.filterByCategory_for(Category.STUDY)){
            System.out.println(t);
        }
    }

    // for문 방식
public List<Todo> filterByCategory_for(Category category) {
    List<Todo> result = new ArrayList<>();
    for (Todo todo : todoList) {
        if (todo.getCategory() == category) {
            result.add(todo);
        }
    }
    return result;
}

// Stream 방식으로 변환
public List<Todo> filterByCategory_stream(Category category) {
    // TODO: 리스트를 스트림으로 변환하세요
    return todoList.stream()
        // TODO: 조건에 맞는 요소만 필터링하세요
        .filter(todo -> todo.getCategory() == category)
        // TODO: 결과를 리스트로 수집하세요
        .collect(Collectors.toList());
}
}
