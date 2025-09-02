/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz_4;

import javax.swing.JOptionPane;

/**
 *
 * @author MSI
 */
public class Quiz_4 {

    /**
     * @param args the command line arguments
     */

public static void main (String[]args){
	
	String [][]matrix= new String[2][2];
	
	matrix[0][0]="juana";
	matrix[0][1]="se quedo";
	matrix[1][0]="mateo";
	matrix[1][1]="no se quedo";
	
	System.out.println(Quiz_4.isEmpty("Juana"));

	System.out.println(Quiz_4.isEmpty(""));
	
	Quiz_4.changeText(matrix, "se quedo", "");
	Quiz_4.readAutomaticStinrMatrix(matrix);
	
	}
	
	public static boolean isEmpty(String value) { //== para textos
		boolean empty = false;
		if (value.equals("")) {
			empty = true;
		}
		return empty;
	}
	
	public static void changeText (String [][] matrix, String oldValue, String newValue) {
		
		if (isEmpty(newValue)==true||isEmpty(oldValue)==true) {
			JOptionPane.showMessageDialog(null, "si");
		}else{
		
	
		for (int i=0; i<matrix.length;i++) {
			for(int j=0;j<matrix[i].length;j++) {
				
				if(matrix[i][j].equals(oldValue)) {
				
					matrix[i][j] = newValue;
				}
			}
		}
		}
	}
	
	public static void readAutomaticStinrMatrix(String [][] matrix) {
		for (int i=0; i<matrix.length;i++) {
			for(int j=0;j<matrix[i].length;j++) {
				System.out.print("|"+matrix[i][j]+"|");
			}
			System.out.println("");
		}
	}
    
}

