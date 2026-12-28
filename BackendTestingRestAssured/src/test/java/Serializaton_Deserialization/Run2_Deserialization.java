package Serializaton_Deserialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Run2_Deserialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {


		FileInputStream fis=new FileInputStream("./file1.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		NFSGame user1=(NFSGame) ois.readObject();

		System.out.println(user1.name);
		System.out.println(user1.level);
		System.out.println(user1.score);
		System.out.println(user1.lives);

	}

}