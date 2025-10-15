package com.example.java_lab82.modules;

import java.io.File;


public interface FileModule {
    boolean supports(File file);
    String name();
    String description();
    void process(File file) throws Exception;
}