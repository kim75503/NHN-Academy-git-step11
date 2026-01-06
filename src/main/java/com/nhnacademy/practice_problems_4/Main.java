package com.nhnacademy.practice_problems_4;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Category;
import com.nhnacademy.Todo;

/*
문제 4: 각 구분별 TODO 개수를 출력하는 코드를 완성하세요.

public void printCategoryStats() {
    System.out.println("=== 구분별 통계 ===");

    // TODO: enum의 모든 값을 가져오는 메서드를 호출하세요
    for (Category category : Category.?()) {
        List<Todo> filtered = filterByCategory(category);
        // TODO: 구분 이름과 필터링된 리스트의 개수를 출력하세요
        System.out.printf("%s: %d건%n",
            category.?(),
            filtered.?());
    }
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

        m.printCategoryStats();

    }

    public void printCategoryStats() {
    System.out.println("=== 구분별 통계 ===");

    // TODO: enum의 모든 값을 가져오는 메서드를 호출하세요
    for (Category category : Category.values()) {
        List<Todo> filtered = filterByCategory(category);
        // TODO: 구분 이름과 필터링된 리스트의 개수를 출력하세요
        System.out.printf("%s: %d건%n",
            category.getDisplayName(),
            filtered.size());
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
