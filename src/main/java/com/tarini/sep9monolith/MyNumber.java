package com.tarini.sep9monolith;


import lombok.Data;

@Data
public class MyNumber { // Plain Old Java Class -> Object

    int i;
    public int increment()
    {
        return ++i;
    }

}
