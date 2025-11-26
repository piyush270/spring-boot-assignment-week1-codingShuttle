package com.codingShuttle.introductionToSpringboot.week1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class DBService{

    private final DB db;

    public DBService(DB db){
        this.db = db;
    }

    public void getData(){
      db.getData();
    }
}
