package Serializaton_Deserialization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import tools.jackson.core.exc.StreamWriteException;
import tools.jackson.databind.DatabindException;
import tools.jackson.databind.ObjectMapper;





class Project1{
	 String projectName;
	 String projectStatus;
	 String teamSize;
	 List<String> teamMembers;
	 ProjectManager projectManager;
	 public Project1(String projectName, String projectStatus, String teamSize, List<String> teamMembers,
			ProjectManager projectManager) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamSize = teamSize;
		this.teamMembers = teamMembers;
		this.projectManager = projectManager;
		
		
		
		
	 }
	 
	 
	 
	 public String getProjectName() {
		return projectName;
	}



	 public void setProjectName(String projectName) {
		 this.projectName = projectName;
	 }



	 public String getProjectStatus() {
		 return projectStatus;
	 }



	 public void setProjectStatus(String projectStatus) {
		 this.projectStatus = projectStatus;
	 }



	 public String getTeamSize() {
		 return teamSize;
	 }



	 public void setTeamSize(String teamSize) {
		 this.teamSize = teamSize;
	 }



	 public List<String> getTeamMembers() {
		 return teamMembers;
	 }



	 public void setTeamMembers(List<String> teamMembers) {
		 this.teamMembers = teamMembers;
	 }



	 public ProjectManager getProjectManager() {
		 return projectManager;
	 }



	 public void setProjectManager(ProjectManager projectManager) {
		 this.projectManager = projectManager;
	 }
}


	 class ProjectManager{
		 
	 
		 String name;
		 String empid;
		 public String getName() {
			 return name;
		 }
		 public void setName(String name) {
			 this.name = name;
		 }
		 public String getEmpid() {
			 return empid;
		 }
		 public void setEmpid(String empid) {
			 this.empid = empid;
		 }
		 public ProjectManager(String name, String empid) {
			super();
			this.name = name;
			this.empid = empid;
		 }
		 
		 
	 
	 }

	 
	 
	 public class Run_1_POJO {

		public static void main(String[]args) throws StreamWriteException, DatabindException, IOException {
			
		
		
ProjectManager pm=new ProjectManager("Amul","123");

		 
		 Project1 pro=new Project1("RestAssured_1", "Completed", "5",List.of("Amul","Anil"), pm);
		 ObjectMapper obj=new ObjectMapper();
		 obj.writeValue(new File("./Project1.json"), pro);
		 System.out.print("Done");
	 }
 }


   
