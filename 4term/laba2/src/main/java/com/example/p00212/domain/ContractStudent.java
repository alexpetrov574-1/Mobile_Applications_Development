package com.example.p00212.domain;

public class ContractStudent extends Student {
    private int _cost;

    private int _contractNumber;

    public int GetCost()
    {
        return _cost;
    }

    public int GetContractNumber()
    {
        return _contractNumber;
    }

    public ContractStudent(String fullName, int cost, int contractNumber)
    {
        super(fullName, "ContractStudent");
        this._cost = cost;
        this._contractNumber = contractNumber;
    }
}
