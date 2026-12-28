package Serializaton_Deserialization;

import java.io.File;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import tools.jackson.databind.ObjectMapper;

//jakson is dependency available in java 
//java  obj--->json---serialization/marshalizing
//json --->java -deserialization/unmarshaling
//to achieve this we add jackson dependency in pom.xml
//jackson is used to create api by developers
//jackson has a class called object mapper which is used to convert java obj to json and vice versa
//which has 2 methods writevalue and readvalue

//jacson is used to develop rest api/webservices
@JsonPropertyOrder(
	
	value = {"createdBy",
			"projectName",
			"teamSize",
			"status"
	}
)

@JsonIgnoreProperties(value = {"status"},allowSetters = true)


class Project{
	@JsonProperty(value="team_Size")
	//POJO class---plain old java object---business logic class in java
	private String projectName;
	private String createdBy;
	private int teamSize;
	private String status;
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}
	
	private Project() {
		//empty constructor is required for deserialization to store the data when we convert
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
public class Run1_JacksonSerialization {
	public static void main(String[] args) {
		Project p=new Project("RestAssured","SDET",10,"Completed");
		ObjectMapper obj=new ObjectMapper();
		obj.writeValue(new File("./Project.json"), p);
		System.out.println("Project.json file is created");
	}
}
