package com.GitLLD;

import java.util.ArrayList;

public class VersionHistory {

	ArrayList<Branch>branchHistory ;
	ArrayList<String>branchCommitMessage ;
	
	public VersionHistory()
	{
		branchHistory = new ArrayList<Branch>();
		branchCommitMessage = new ArrayList<String>();
	}
	
	public void addVersionHistory(Branch b, String message)
	{
		branchHistory.add(b);
		branchCommitMessage.add(message);
		
	}
}
