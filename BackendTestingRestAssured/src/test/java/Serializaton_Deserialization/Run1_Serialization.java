package Serializaton_Deserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//java obj---->binary data[.txt/.ser](serialization)
//binary data---->java obj(deserialization)
//to achieve serialization we have a class called ObjectOutputStream--we have method called write object to store 
//to store data in file we have a class called FileOutputStream
//to access that file we have a class called FileInputStream
//to achieve deserialization we have a class called ObjectInputStream--we have method called read object to read data from file


//to achieve serialization we need to implememt a marker interface called Serializable
//marker interface is an interface which does not have any method
class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int lives;
	public NFSGame(String name, int level, long score, int lives) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.lives = lives;
	}
}

public class Run1_Serialization {
	public static void main(String[] args) throws IOException {
		NFSGame user1=new NFSGame("Amul", 5, 2000, 4);//i want to store this object in file
		FileOutputStream fos=new FileOutputStream("./file1.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(user1);
		System.out.println("Object is stored in file");
	}
}
