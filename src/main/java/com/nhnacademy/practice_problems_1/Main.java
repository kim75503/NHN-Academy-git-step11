package com.nhnacademy.practice_problems_1;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
연습: 제목 검색
문제 1: 제목에 키워드가 포함된 TODO를 검색하는 메서드를 완성하세요.

public List<Todo> searchByTitle(String keyword) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 제목에 keyword가 포함되어 있는지 확인하세요
        if (todo.getTitle().?(keyword)) {
            // TODO: 결과 리스트에 todo를 추가하세요
            result.?(todo);
        }
    }

    return result;
}
 */
public class Main {
   public static List<Todo> todoList = new ArrayList<>();
    public static void main(String[] args) {
        todoList.add(new Todo("자바 공부", 3,false));
        todoList.add(new Todo("스트림 연습", 2,false));
        todoList.add(new Todo("운동하기", 1,true));
        todoList.add(new Todo("자바 과제 제출", 3,false));

        Main m = new Main();

        
        List<Todo> result = m.searchByTitle("자바");
        for(Todo t : result){
            System.out.println(t);
        }

    
        
    }

    public List<Todo> searchByTitle(String keyword) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        // TODO: 제목에 keyword가 포함되어 있는지 확인하세요
        if (todo.getTitle().contains(keyword)) {
            // TODO: 결과 리스트에 todo를 추가하세요
            result.add(todo);
        }
    }

    return result;
}
}
