package com.GitLLD;

import java.util.Objects;

public class Files {
	int fileId;
	String fileName;
	String fileContent;
	boolean status = false;
	
	static int numOfFiles =  0 ;
	
	public Files(String name, String content)
	{
		this.fileId = ++numOfFiles;
		this.fileName = name;
		this.fileContent = content;
		
	}
	
	public Files(Files f)
	{
		this.fileId  = f.fileId;
		this.fileName = f.fileName;
		this.fileContent  = f.fileContent;
		this.status = f.status;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(this == obj)return true;
		
		if(obj == null || getClass()!=obj.getClass())return false;
	
		Files other = (Files)obj;
		
		return this.fileId == other.fileId;
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(fileId); // or fileName
	}
	
}
