package com.example.LSP;

public class WritableNotLSPList extends NotLSPList {

    public WritableNotLSPList(int limit,boolean generateAtStart,int population) {
        super(limit,generateAtStart,population);
    }
    public WritableNotLSPList(int limit,boolean generateAtStart) {
        super(limit,generateAtStart);
    }

    public int add() throws Exception{
        int value = (int) (Math.random() * this.limit);
        this.LspList.add(value);
        return value;
    }
}
