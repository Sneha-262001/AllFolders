package Serializaton_Deserialization;

import java.io.File;

import tools.jackson.databind.ObjectMapper;

//convert json back to java
public class Run2_JacksonDeserialization {
	public static void main(String[] args) {
		ObjectMapper obj=new ObjectMapper();
	Project pobj = obj.readValue(new File("./Project.json"), Project.class);
	System.out.println(pobj.getProjectName());
	System.out.println(pobj.getCreatedBy());
	System.out.println(pobj.getTeamSize());
	System.out.println(pobj.getStatus());
		System.out.println("Project.json file is converted back to java object");
	}

}


//jackson annotations:
//jackson are used to manage the json file properties during serialization and deserialization process.
//1.jsonpropertyOrder: it is used to manage the order of the properties in json file during serialization process.
//it is used to change the order

//2.jsonIgnoreProperties--used to control the data exposed via json file
//if i dont want to expose a data we can use ignoreproperties

//3.jsonProperty---used to map the json keyword between json and java object
//to ignore the spaces 


