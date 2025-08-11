package com.GitLLD;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Git {
	
	int gitId;
	String gitLocation;
	int currentBranchId;
	ArrayList<Branch> gitBranches;
	ArrayList<VersionHistory> gitBranchVersion;
	
	public Git(String location)
	{
		this.gitLocation = location;
		this.gitBranches = new ArrayList<Branch>();
		Branch b = new Branch(new ArrayList<Files>(), new ArrayList<Packages>());
		this.gitBranches.add(b);
		this.currentBranchId = 0;
		this.gitBranchVersion = new ArrayList<VersionHistory>();
		gitBranchVersion.add(new VersionHistory());
		
	}
	
	public Git(String location, ArrayList<Files> f, ArrayList<Packages> p)
	{
		this.gitLocation = location;
		this.gitBranches = new ArrayList<Branch>();
		Branch b = new Branch(f,p);
		this.gitBranches.add(b);
		this.currentBranchId = 0;
		this.gitBranchVersion = new ArrayList<VersionHistory>();
		gitBranchVersion.add(new VersionHistory());
	}
	
	public void createBranch(String name )
	{
		Branch currBranch = gitBranches.get(currentBranchId);
		ArrayList<Files> f  = new ArrayList<Files>();
		for(int i = 0 ;i< currBranch.branchFileList.size();i++)
		{
			
			if(currBranch.branchFileList.get(i).status==true)f.add(new Files(currBranch.branchFileList.get(i)));
		}
		
		ArrayList<Packages> p = new ArrayList<Packages>();
		
		for(int i=  0 ;i<currBranch.branchPackageList.size();i++)
		{
			
			p.add(new Packages(currBranch.branchPackageList.get(i)));
		}
		Branch nb = new Branch(name,f,p);
		
		gitBranches.add(nb);
		
		gitBranchVersion.add(new VersionHistory());
	}
	
	
	
	public void changeBranch(String branchName)
	{
		Branch B = gitBranches.get(currentBranchId);
		int flag = 0;
		for(int i = 0 ;i<gitBranches.size();i++)
		{
			if(gitBranches.get(i).branchName == branchName)
			{
				
				flag =1;
				currentBranchId = i;
				
			}
		}
		
		
		if(flag ==0)
		{
			System.out.println("NO such branch Exist !!");
		}else
		{
			ArrayList<Files> torem = new ArrayList<Files>();
			for(Files f: B.branchFileList)
			{
				if(f.status==false)
				{
					torem.add(f);
				}
			}
			
			for(Files f:torem)
			{
				B.branchFileList.remove(f);
			}
			
			ArrayList <Packages> remPackages = new ArrayList<Packages>();
			for(Packages p : B.branchPackageList)
			{
				if(p.status==false)
				{
					int flag2 = 0;
					ArrayList<Files> remFiles = new ArrayList<Files>();
					for(Files f:p.fileList)
					{
						if(f.status==false)
						{
							remFiles.add(f);
						}else
						{
							flag2 = 1;
						}
					}
					
					for(Files f:remFiles)
					{
						p.fileList.remove(f);
					}
					
					if(flag2 ==0)remPackages.add(p);
				}
			}
			
			for(Packages p:remPackages)
			{
				B.branchPackageList.remove(p);
			}
		}
		
		
	}
	
	public void commitChangesinBranch(String message)
	{
		Branch b = gitBranches.get(currentBranchId);
		
		for(Files f : b.branchFileList)
		{
			if(f.status == false)
			{
				f.status = true;
			}
		}
		
		for(Packages p: b.branchPackageList)
		{
			if(p.status == false)
			{
				for(Files f: p.fileList)
				{
					if(f.status == false)
					{
						f.status = true;
					}
				}
				p.status = true;
			}
		}
		
		VersionHistory vh = gitBranchVersion.get(currentBranchId);
		Branch currBranch = gitBranches.get(currentBranchId);
		Branch cpBranch = new Branch(currBranch);
		vh.branchCommitMessage.add(message);
		vh.branchHistory.add(cpBranch);
		
		
	}
	
	public void addFile(Files f)
	{
		Branch currBranch = gitBranches.get(currentBranchId);
		currBranch.addFile(f);
		
	}
	
	public void addPackage(Packages p)
	{
		Branch currBranch = gitBranches.get(currentBranchId);
		currBranch.addPackage(p);
		
	}
	public void addFileToPackage(String name, Files f)
	{
		Branch currBranch = gitBranches.get(currentBranchId);
		
		currBranch.addFiletoPackage(name, f);
		
	}
	
	public void mergeBranch(String b2)
	{
		// merges b2 to b1....
		String b1 = gitBranches.get(currentBranchId).branchName;
		int f1= 0;
		int f2 = 0;
		Branch br1 = null;
		Branch br2 = null;
		
		for(int i =0 ;i<gitBranches.size();i++)
		{
			if(gitBranches.get(i).branchName == b1) {
				f1=1;
				br1 = gitBranches.get(i);
			}
			
			if(gitBranches.get(i).branchName == b2) {
				f2 =1;
				br2 = gitBranches.get(i);
			}
		}
		
		if(f1 ==1&& f2==1)
		{
			
			Set<Files> f = new HashSet<>();
			for(int i = 0 ;i<br1.branchFileList.size();i++)
			{
				f.add(br1.branchFileList.get(i));
			}
			
			ArrayList<Files> nf = new ArrayList<Files>();
			
			for(int i = 0 ;i<br2.branchFileList.size();i++)
			{
				if(f.add(br2.branchFileList.get(i))==true)
				{
					nf.add(new Files(br2.branchFileList.get(i)));
				}
			}
			
			for(int i= 0 ;i<nf.size();i++)
			{
				nf.get(i).status = false;
				br1.branchFileList.add(nf.get(i));
			}
			
	
			
			Set<Packages> p = new HashSet<>();
			
			for(int i = 0 ;i<br1.branchPackageList.size();i++)
			{
				p.add(br1.branchPackageList.get(i));
			}
			
			ArrayList<Packages> np = new ArrayList<Packages>();
			
			for(int i = 0 ;i<br2.branchPackageList.size();i++)
			{
				if(p.add(br2.branchPackageList.get(i))==true);
				{
					np.add(new Packages(br2.branchPackageList.get(i)));
				}
			}
			
			for(int i = 0 ;i<np.size();i++)
			{
				np.get(i).setStatus(false);
				br1.branchPackageList.add(np.get(i));
			}

			
		}else
		{
			if(f1==0)
			{
				System.out.println("Branch name "+b1+" does not exist !!");
			}else
			{
				System.out.println("Branch name "+b2+" does not exist !!");
			}
		}
	}
}
