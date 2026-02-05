package com.example.LSP;

public class ReadOnlyLSPList extends LSPList{

    public ReadOnlyLSPList(int limit,boolean generateAtStart,int population) {
        super(limit,generateAtStart,population);
    }
    public ReadOnlyLSPList(int limit,boolean generateAtStart) {
        super(limit,generateAtStart);
    }

    public int add() throws Exception {
        throw new Exception("this is a ReadOnly LSP List");
    }
    

}
