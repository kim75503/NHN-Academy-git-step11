package com.nhnacademy.practice_problems_10;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Category;
import com.nhnacademy.Todo;

/*
연습: 다중 조건 검색
문제 10: 다중 조건 검색 메서드에서 조건을 스킵하는 로직을 완성하세요.

public List<Todo> search(String keyword, Category category, Boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // 제목 검색 (keyword가 null이거나 빈 문자열이면 스킵)
        // TODO: 문자열이 비어있는지 확인하는 메서드를 호출하세요
        if (keyword != null && !keyword.?()) {
            if (!todo.getTitle().contains(keyword)) {
                // TODO: 반복문을 다음으로 넘기는 키워드를 사용하세요
                ?;
            }
        }

        // 구분 필터 (category가 null이면 스킵)
        // TODO: null이 아닌지 비교하는 연산자를 사용하세요
        if (category ? null) {
            if (todo.getCategory() != category) {
                continue;
            }
        }

        // 완료 여부 필터
        if (done != null) {
            if (todo.isDone() != done) {
                continue;
            }
        }

        result.add(todo);
    }

    return result;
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

        
        for(Todo t : m.search("java", Category.STUDY , true)){
            System.out.println(t);
        }
    }


    public List<Todo> search(String keyword, Category category, Boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // 제목 검색 (keyword가 null이거나 빈 문자열이면 스킵)
        // TODO: 문자열이 비어있는지 확인하는 메서드를 호출하세요
        if (keyword != null && !keyword.isEmpty()) {
            if (!todo.getTitle().contains(keyword)) {
                // TODO: 반복문을 다음으로 넘기는 키워드를 사용하세요
                    continue;
            }
        }

        // 구분 필터 (category가 null이면 스킵)
        // TODO: null이 아닌지 비교하는 연산자를 사용하세요
        if (category != null) {
            if (todo.getCategory() != category) {
                continue;
            }
        }

        // 완료 여부 필터
        if (done != null) {
            if (todo.isDone() != done) {
                continue;
            }
        }

        result.add(todo);
    }

    return result;
}


}
