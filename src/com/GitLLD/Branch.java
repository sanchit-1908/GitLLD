package com.GitLLD;

import java.util.ArrayList;

public class Branch {
	int branchId;
	String branchName;
	ArrayList<Files> branchFileList;
	ArrayList<Packages> branchPackageList;
	boolean status = false;
	static int noOfBranches = 0;
	
	public Branch(ArrayList<Files> f, ArrayList<Packages> p)
	{
		this.branchName = "main";
		
		this.branchFileList = new ArrayList<Files>();
		for(int i = 0 ;i<f.size();i++)
		{
			this.branchFileList.add(f.get(i));
		}
		
		this.branchPackageList = new ArrayList<Packages>();
		for(int i = 0 ;i<p.size();i++)
		{
			this.branchPackageList.add(p.get(i));
		}
		
		this.branchId = ++ noOfBranches;
	}
	
	
	
	public Branch (String name, ArrayList<Files> f, ArrayList<Packages> p)
	{
		this.branchName = name;
		this.branchFileList = new ArrayList<Files>();
		
		for(int i = 0 ;i<f.size();i++)
		{
			this.branchFileList.add(f.get(i));
		}
		
		this.branchPackageList = new ArrayList<Packages>();
		for(int i = 0 ;i<p.size();i++)
		{
			this.branchPackageList.add(p.get(i));
		}
		
		this.branchId = ++ noOfBranches;
	}
	
	public Branch(Branch b)
	{
		this.branchId = b.branchId;
		this.branchName = b.branchName;
		this.branchFileList = b.branchFileList;
		this.branchPackageList =  b.branchPackageList;
		this.status  = b.status;
	}
	
	public void addFile(Files f)
	{
		this.branchFileList.add(f);
	}
	
	public void addPackage(Packages P)
	{
		this.branchPackageList.add(P);
	}
	
	public void addFiletoPackage(String name, Files f)
	{
		Packages p =null;
		for(int i=0;i< branchPackageList.size();i++)
		{
			if(branchPackageList.get(i).packageName.equals(name))
			{
				p = branchPackageList.get(i);
				break;
			}

		}
		
		p.addFile(f);
		
		
	}
	
	@Override
	public String toString()
	{
		return "Branch : " + this.branchName + "\nFile List size : " + this.branchFileList.size()
		+ "\nPackage List size : " + this.branchPackageList.size();
	}
	
	
	
}
