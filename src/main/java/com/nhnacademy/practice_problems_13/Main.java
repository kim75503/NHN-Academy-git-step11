package com.nhnacademy.practice_problems_13;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.Todo;

/*
문제 13: Stream으로 총 예상 시간을 계산하는 코드를 완성하세요.

int totalHours = todoList.stream()
    // TODO: 각 todo의 hours를 int로 변환하세요
    .?(Todo::getHours)
    // TODO: 합계를 계산하세요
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

        int totalHours = todoList.stream()
            // TODO: 각 todo의 hours를 int로 변환하세요
            .mapToInt(Todo::getHour)
            // TODO: 합계를 계산하세요
            .sum();

    
        System.out.println(totalHours);
    }

}
