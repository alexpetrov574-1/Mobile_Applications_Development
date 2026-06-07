package com.example.p00212.domain;

public class TargetStudent extends Student
{
    private String _company;
    private int _contractNumber;

    public String GetCompany() {
        return _company;
    }

    public int GetContractNumber() {
        return _contractNumber;
    }

    public TargetStudent(String fullName, String company,
                         int contractNumber)
    {
        super(fullName, "TargetStudent");
        this._company = company;
        this._contractNumber = contractNumber;
    }
}
