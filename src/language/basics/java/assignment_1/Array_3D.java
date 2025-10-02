package language.basics.java.assignment_1;

public class Array_3D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		        // 3D array: semesters -> subjects -> {subject name, marks}
		        String[][][] data = {
		            { // Semester 1
		                {"Math1", "78"},
		                {"Physics", "85"},
		                {"Chemistry", "21"},
		                {"Computer Program", "74"},
		                {"Engineering Drawing", "88"},
		                {"Basic electronics", "79"}
		            },
		            { // Semester 2  
		            
		                {"Mathematics II", "82"},
		                {"Mechanics", "77"},
		                {"E.V.S", "93"},
		                {"Basic Electronics", "19"},
		                {"Engineering Physics", "24"},
		                {"Engineering Graphics", "90"}
		            },
		            { // Semester 3
		                {"D.S", "88"},
		                {"D.M", "81"},
		                {"D.E", "76"},
		                {"O.S", "32"},
		                {"S.S", "85"},
		                {"OOPS", "78"}
		            },
		            { // Semester 4
		                {"Algo", "91"},
		                {"C.N", "73"},
		                {"D.S", "19"},
		                {"MICROPROCESSOR", "80"},
		                {"C.E", "76"},
		                {"S.E", "87"}
		            }
		        };

		        // Print Semester 2 Subject 4 and 5 names
		        System.out.println("Semester 2 Subject 4 Name: " + data[1][3][0]); 
		        System.out.println("Semester 2 Subject 5 Name: " + data[1][4][0]); 

		        // Print Semester 4 Subject 3 and 6 Marks
		        System.out.println("Semester 4 Subject 3 Marks: " + data[3][2][1]); 
		        System.out.println("Semester 4 Subject 6 Marks: " + data[3][5][1]); 
		    }
		

	}


