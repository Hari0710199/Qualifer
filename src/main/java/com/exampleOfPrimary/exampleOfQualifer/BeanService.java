package com.exampleOfPrimary.exampleOfQualifer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BeanService {

    @Autowired
    private BeanInterface bean;

}