package com.firstproject.introduction.Introductiontospringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DBservice {
    @Autowired
//  DevDb db;
    private DB db;
   String getData(){
       return db.getData();
    }
}
