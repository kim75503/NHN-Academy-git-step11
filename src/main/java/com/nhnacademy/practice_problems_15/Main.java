package com.nhnacademy.practice_problems_15;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;
import com.nhnacademy.TodoService;

/*
문제 15: 검색 메뉴 UI를 완성하세요.

private void showSearchMenu() {
    System.out.println("=== 검색 메뉴 ===");
    System.out.println("1. 제목 검색");
    System.out.println("2. 구분별 조회");
    System.out.println("3. 중요도별 조회");
    System.out.println("4. 오늘 마감");
    System.out.println("5. 이번주 마감");
    System.out.println("6. 미완료만");
    System.out.println("0. 뒤로");
    System.out.print("선택 > ");

    String choice = reader.readLine();

    switch (choice) {
        case "1":
            System.out.print("검색어: ");
            String keyword = reader.readLine();
            // TODO: 제목으로 검색하는 메서드를 호출하세요
            List<Todo> results = service.?(keyword);
            printSearchResult(results, "제목 검색");
            break;
        case "4":
            // TODO: 오늘 마감인 TODO를 조회하는 메서드를 호출하세요
            List<Todo> todayTodos = service.?();
            printSearchResult(todayTodos, "오늘 마감");
            break;
        case "6":
            // TODO: 완료 여부로 필터링하는 메서드를 호출하세요 (미완료 = false)
            List<Todo> incomplete = service.?(false);
            printSearchResult(incomplete, "미완료");
            break;
        // ...
    }
}
 */
public class Main {
    public static List<Todo> todoList = new ArrayList<>();

    public static void main(String[] args) {
    }

    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    TodoService service = new TodoService();

    private void showSearchMenu() throws IOException {
    System.out.println("=== 검색 메뉴 ===");
    System.out.println("1. 제목 검색");
    System.out.println("2. 구분별 조회");
    System.out.println("3. 중요도별 조회");
    System.out.println("4. 오늘 마감");
    System.out.println("5. 이번주 마감");
    System.out.println("6. 미완료만");
    System.out.println("0. 뒤로");
    System.out.print("선택 > ");

    String choice = reader.readLine();

    switch (choice) {
        case "1":
            System.out.print("검색어: ");
            String keyword = reader.readLine();
            // TODO: 제목으로 검색하는 메서드를 호출하세요
            List<Todo> results = searchByTitle(keyword);
            printSearchResult(results, "제목 검색");
            break;
        case "4":
            // TODO: 오늘 마감인 TODO를 조회하는 메서드를 호출하세요
            List<Todo> todayTodos = getDueToday();
            printSearchResult(todayTodos, "오늘 마감");
            break;
        case "6":
            // TODO: 완료 여부로 필터링하는 메서드를 호출하세요 (미완료 = false)
            List<Todo> incomplete = filterByDone(false);
            printSearchResult(incomplete, "미완료");
            break;
        // ...
    }
}


public List<Todo> searchByTitle(String keyword) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getTitle().contains(keyword)) {
            result.add(todo);
        }
    }

    return result;
}

public List<Todo> getDueToday() {
    LocalDate today = LocalDate.now();
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.getDueDate().isEqual(today)) {
            result.add(todo);
        }
    }

    return result;
}

public List<Todo> filterByDone(boolean done) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        if (todo.isDone() == done) {
            result.add(todo);
        }
    }

    return result;
}

private void printSearchResult(List<Todo> list, String title) {
    System.out.println("=== " + title + " ===");

    if (list == null || list.isEmpty()) {
        System.out.println("결과가 없습니다.");
        return;
    }

    for (Todo todo : list) {
        System.out.println(todo);
    }
}

}
