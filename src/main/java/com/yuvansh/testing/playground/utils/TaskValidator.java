package com.yuvansh.testing.playground.utils;

public class TaskValidator {
     // simple method easy to test.
    public boolean isValidTask(String description){
        if(description == null || description.isBlank()){
            return false;
        }
        if(description.length() < 5){
            return false;
        }
      return true;
    }
}
