package com.example.p00212.domain;

public class Student
{
    private String _fullName;

    private String _propertyStudent;

    public String GetFullName()
    {
        return _fullName;
    }

    public String GetPropertyStudent() { return _propertyStudent; };

    public Student(String fullName, String propertyStudent)
    {
        this._fullName = fullName;
        this._propertyStudent = propertyStudent;
    }
}
