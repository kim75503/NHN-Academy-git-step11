package com.nhnacademy.practice_problems_6;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
문제 6: 이번주 마감인 TODO를 조회하는 메서드를 완성하세요.

import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public List<Todo> getDueThisWeek() {
    LocalDate today = LocalDate.now();
    // TODO: 이번주 월요일을 구하세요 (오늘이 월요일이면 오늘)
    LocalDate startOfWeek = today.with(
        TemporalAdjusters.?(DayOfWeek.MONDAY));
    // TODO: 이번주 일요일을 구하세요 (오늘이 일요일이면 오늘)
    LocalDate endOfWeek = today.with(
        TemporalAdjusters.?(DayOfWeek.SUNDAY));

    return filterByDueDateRange(startOfWeek, endOfWeek);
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

        for(Todo t : m.getDueThisWeek()){
            System.out.println(t);
        }

        

    }

    public List<Todo> getDueThisWeek() {
    LocalDate today = LocalDate.now();
    // TODO: 이번주 월요일을 구하세요 (오늘이 월요일이면 오늘)
    LocalDate startOfWeek = today.with(
        TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    // TODO: 이번주 일요일을 구하세요 (오늘이 일요일이면 오늘)
    LocalDate endOfWeek = today.with(
        TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

    return filterByDueDateRange(startOfWeek, endOfWeek);
    
}
public List<Todo> filterByDueDateRange(LocalDate from, LocalDate to) {
    List<Todo> result = new ArrayList<>();

    for (Todo todo : todoList) {
        LocalDate dueDate = todo.getDueDate();

        // from <= dueDate <= to
        if (!dueDate.isBefore(from) && !dueDate.isAfter(to)) {
            result.add(todo);
        }
    }

    return result;
}
}
