package com.nhnacademy.practice_problems_2;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
문제 2: 대소문자를 구분하지 않고 검색하려면 어떻게 수정해야 하나요?

public List<Todo> searchByTitleIgnoreCase(String keyword) {
    List<Todo> result = new ArrayList<>();
    // TODO: keyword를 소문자로 변환하세요
    String lowerKeyword = keyword.?();

    for (Todo todo : todoList) {
        // TODO: 제목을 소문자로 변환 후 lowerKeyword 포함 여부 확인
        if (todo.getTitle().?().?(lowerKeyword)) {
            result.add(todo);
        }
    }

    return result;
}
 */
public class Main {
    public static List<Todo> todoList = new ArrayList<>();
        
    
    public static void main(String[] args) {
        todoList.add(new Todo("java study", 3,false));
        todoList.add(new Todo("stream practice", 2,false));
        todoList.add(new Todo("runnig", 1,true));
        todoList.add(new Todo("java home work", 3,false));

        Main m = new Main();

        
        List<Todo> result = m.searchByTitleIgnoreCase("Java");
        for(Todo t : result){
            System.out.println(t);
        }

        
    }

    public List<Todo> searchByTitleIgnoreCase(String keyword) {
    List<Todo> result = new ArrayList<>();
    // TODO: keyword를 소문자로 변환하세요
    String lowerKeyword = keyword.toLowerCase();

    for (Todo todo : todoList) {
        // TODO: 제목을 소문자로 변환 후 lowerKeyword 포함 여부 확인
        if (todo.getTitle().toLowerCase().contains(lowerKeyword)) {
            result.add(todo);
        }
    }

    return result;
}

}
