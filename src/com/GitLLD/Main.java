package com.GitLLD;

import java.util.ArrayList;

public class Main {

	public static void main(String [] args)
	{
		Files f1 = new Files("1.txt", "HI !!");
		Files f2 = new Files("2.txt", "Hi guys");
		
		Files f3 = new Files("3.txt", "Hello");
		Files f4 = new Files("4.txt", "HELLO !!");
		
		ArrayList<Files> files = new ArrayList<Files>();
		files.add(f3);
		files.add(f4);
		
		ArrayList<Files> filesList = new ArrayList<Files>();
		filesList.add(f1);
		filesList.add(f2);
		
		Packages p1 = new Packages("LLD", filesList);
		ArrayList<Packages> pl = new ArrayList<Packages>();
		pl.add(p1);
		
		Files f5 = new Files("5.txt" , "HELLO GUYS !!");
		
		Git git = new Git("/Home");
		git.addFile(f1);
		git.addFile(f2);
		git.addPackage(p1);
		
//		git.commitChangesinBranch("First commit");
		
		git.createBranch("master" );  
		git.changeBranch("master");
		git.addFile(f5);
		git.commitChangesinBranch("First Commit");
		
		git.changeBranch("main");
		
		
		Branch curr = git.gitBranches.get(git.currentBranchId);
		System.out.println(curr);
		
		
//		
		git.changeBranch("master");
		curr = git.gitBranches.get(git.currentBranchId);
		System.out.println(curr);
//		
//		
//		System.out.println("\nBefore merging with master branch: ");
//		git.changeBranch("main");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
//		git.changeBranch("master");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
//		
//		git.changeBranch("main");  
//		git.mergeBranch("master");
//		
//		System.out.println("\nAfter Merging with master: ");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
//		System.out.println("-------------------------------------------------------------");
//		
//		git.changeBranch("master");
//		
//		System.out.println("\n branch changed to master");
//		git.changeBranch("main");
//		System.out.println("\n branch changed to main");
//		
//		System.out.println("\nChanging the branch without commiting the merged part: ");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
//		
//		git.mergeBranch("master");
//		git.commitChangesinBranch("merged then commited");
//		
//		git.changeBranch("master");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
//		git.changeBranch("main");
//		
//		System.out.println("Changing the branch after commiting the merged part:\n");
//		System.out.println(git.gitBranches.get(git.currentBranchId));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
