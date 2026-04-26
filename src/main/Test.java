package main;

import java.util.Scanner;

import entity.Student;
import Helper.OutputHelper;
import Repository.StudentRepository;

public class Test {

	public static void main(String[] args) {
		//scanner
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name of student : ");
		String name = sc.next();
		
		//Required objects
		StudentRepository repository = new StudentRepository();
		OutputHelper helper = new OutputHelper();

		//switch case
		switch (name) {
		case "Ram": {
			//get student object
			Student ram = repository.getRamObject();
			// print student object
			helper.printStudentDetails(ram);
			break;
		}
		case "Sham": {
			Student Sham = repository.getShamObject();
			helper.printStudentDetails(Sham);
			break;
		}
		case "Rohit": {
			Student  Rohit = repository.getRohitObject();
			helper.printStudentDetails(Rohit);
			break;
		}
		case "Yash": {
			Student Yash = repository.getYashObject();
			helper.printStudentDetails(Yash);
			break;
		}
		case "Neha": {
			Student Neha = repository.getNehaObject();
			helper.printStudentDetails(Neha);
			break;
		}
		case "Pooja": {
			Student Pooja = repository.getPoojaObject();
			helper.printStudentDetails(Pooja);
			break;
		}
		case "Michael": {
			Student Michael = repository.getMichaelObject();
			helper.printStudentDetails(Michael);
			break;
		}
		case "Jeeva": {
			Student Jeeva = repository.getJeevaObject();
			helper.printStudentDetails(Jeeva);
			break;
		}
		case "Tejas": {
			Student Tejas = repository.getTejasObject();
			helper.printStudentDetails(Tejas);
			break;
		}
		case "Akshay": {
			Student Akshay = repository.getAkshayObject();
			helper.printStudentDetails(Akshay);
			break;
		}
		default:
			System.err.println("Please enter a proper name ");
		}

	}

}