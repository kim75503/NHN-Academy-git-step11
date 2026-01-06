package com.nhnacademy;

import java.time.LocalDate;

public class Todo {
    private static int Countid = 1;

    private int id;
    private String title;
    private int hour;
    private boolean done;
    private Category Enum ;
    private Priority importance;
    private LocalDate dueDate;   // ✅ 추가


    public Todo(String title, int hour, boolean done){
        this.id = Countid++;
        this.title = title;
        this.hour = hour;
        this.done = done;


    }

    public Todo(String title, int hour, boolean done, LocalDate dueDate) {
    this.id = Countid++;
    this.title = title;
    this.hour = hour;
    this.done = done;
    this.dueDate = dueDate;
}



    public Todo(String title, int hour, boolean done, int selEnum, int selimportance){
        this.id = Countid++;
        this.title = title;
        this.hour = hour;
        this.done = done;
        this.Enum = Category.fromCategory(selEnum);
        this.importance = Priority.fromlevel(selimportance);
        
    }


    public int getid() {
        return id;
    }


    public int getHour() {
        return this.hour;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isDone(){
        return this.done;
        
    }

    public Category getCategory() {
        return this.Enum;
    }

    public Priority getImportance() {
        return this.importance;
    }

    public LocalDate getDueDate() {
    return dueDate;
}

    public void setTitle(String title){
        this.title = title;
    }

     public void sethour(int hour){
        this.hour = hour;
    }

    



    public String toString() {
        return "Todo{title = '" + this.title + "', hour = " +this.hour+", done = " + this.done+
        ", Category = " + this.Enum+", Priority = " + this.importance + ", date = " + this.dueDate+"}";
    }

    
}