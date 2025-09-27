package com.globaldocs.factory;

public interface Document {
    void validate();
    void process();
    void handleErrors();
}