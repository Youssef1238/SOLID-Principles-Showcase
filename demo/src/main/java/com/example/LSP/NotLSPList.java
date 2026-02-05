package com.example.LSP;

import java.util.ArrayList;
import java.util.List;

// though "NotLSPList" but it follows the LSP !

public class NotLSPList {
    protected List<Integer> LspList;
    protected int limit;

    public NotLSPList(int limit , boolean generateAtStart, int population) {
        this.LspList = new ArrayList<Integer>();
        for(int i = 0;i<population;i++) {
            this.LspList.add((int) (Math.random() *limit));
        }
        this.limit = limit;
    } 

    public NotLSPList(int limit , boolean generateAtStart) {
        this(limit, generateAtStart, 1);
    } 

    

    public int fetch(int index) throws Exception{
        if(this.LspList.size()> index) return this.LspList.get(index);
        throw new Exception("this index ["+index+"] is beyond the size of the list");
    }
}
