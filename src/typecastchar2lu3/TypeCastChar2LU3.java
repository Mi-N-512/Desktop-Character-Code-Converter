/* Contributor 2020 06 24
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package typecastchar2lu3;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class TypeCastChar2LU3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int num;
        String numStr;
        char ch;
        numStr = JOptionPane.showInputDialog("type in a character");
        ch= numStr.charAt(0);
        num = (int) ch;
        System.out.println(num);
        
        
        
        
        
    }
    
}
