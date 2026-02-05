package com.example.LSP;

import java.util.ArrayList;
import java.util.List;


public class LSPList {
    protected List<Integer> LspList;
    protected int limit;

    public LSPList(int limit , boolean generateAtStart, int population) {
        this.LspList = new ArrayList<Integer>();
        for(int i = 0;i<population;i++) {
            this.LspList.add((int) (Math.random() *limit));
        }
        this.limit = limit;
    } 

    public LSPList(int limit , boolean generateAtStart) {
        this(limit, generateAtStart, 1);
    } 

    public int add() throws Exception{
        int value = (int) (Math.random() *limit);
        this.LspList.add(value);
        return value;
    }

    public int fetch(int index) throws Exception{
        if(this.LspList.size()> index) return this.LspList.get(index);
        throw new Exception("this index ["+index+"] is beyond the size of the list");
    }
}
