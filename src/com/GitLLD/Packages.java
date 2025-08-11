package com.GitLLD;


import java.util.ArrayList;
import java.util.Objects;

public class Packages {
	int packageId;
	String packageName;
	ArrayList<Files> fileList;
	boolean status = false;
	static int noOfPackages = 0;
	
	public Packages(String name)
	{
		this.packageName = name;
		this.packageId = ++noOfPackages;
		this.fileList = new ArrayList<Files>();
		
	}
	public Packages(String name, ArrayList<Files> fileList)
	{
		this.packageName = name;
		this.fileList = new ArrayList<Files>();
		this.packageId = ++noOfPackages;
		
		for(int i = 0 ;i<fileList.size();i++)
		{
			this.fileList.add(fileList.get(i));
		}
	}
	
	public Packages(Packages p)
	{
		this.packageId = p.packageId;
		this.packageName = p.packageName;
		this.fileList = new ArrayList<Files>();
		for(Files f: p.fileList)
		{
			this.fileList.add(new Files(f));
		}
		
		this.status = p.status;
	}
	
	public void addFile(Files file)
	{
		this.fileList.add(file);
	}
	
	public void getAllFiles()
	{
		for(int i = 0;i<fileList.size();i++)
		{
			System.out.println(fileList.get(i).fileName);
		}
	}
	
	@Override
	public boolean equals (Object obj)
	{
		if(this == obj) return true;
		
		if(obj == null  || getClass() != obj.getClass()) return false;
		
		Packages other = (Packages)obj;
		
		return this.packageId == other.packageId;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(packageId);
	}
	
	public void setStatus (boolean b)
	{
		this.status = b;
		for(int i = 0 ;i<this.fileList.size();i++)
		{
			this.fileList.get(i).status = b;
		}
	}
	
}
