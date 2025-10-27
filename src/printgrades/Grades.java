/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */
public class Grades {
  public enum GradeCode{A_PLUS, A, B, C}
  public String[] GradeDescription= {"EXCELLENT", "VERY GOOD", "GOOD", "SATISFACTORY"};
  
  public void gradeDetail(GradeCode code)
{
  switch(code)
        {
        case A_PLUS: 
            System.out.println("EXCELLENT");
            break;
        case A: 
            System.out.println("VERY GOOD");
            break;
        case B:
            System.out.println("GOOD");
            break;
        case C: 
            System.out.println("SATISFACTORY");
            break;
        default:
            System.out.println("NOT VALID CODE");
            break;
        }
    }
}
