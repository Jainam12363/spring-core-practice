package com.app.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class MyCollection {
	
	private List mylist; 
	private Set myset;
	private Map mymap;
	public MyCollection(List mylist, Set myset, Map mymap) {
		super();
		this.mylist = mylist;
		this.myset = myset;
		this.mymap = mymap;
	}
	public List getMylist() {
		return mylist;
	}
	public Set getMyset() {
		return myset;
	}
	public Map getMymap() {
		return mymap;
	}

}
