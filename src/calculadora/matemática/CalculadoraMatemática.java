
package calculadora.matemática;

/**
 *
 * @author leonardo
 */
public class CalculadoraMatemática {

    //Atributos Privados
    private double num1;
    private double num2;
    
    
    // Constructor por defecto
    public  CalculadoraMatemática() {
    
     this.num1 = 0;
     this.num2 = 0;
     
    }
     
    
     //Método para establecer números
     public void establecerNumeros (double num1 , double num2){

         this.num1 = num1;
         this.num2 = num2;
         
     }
       //  Métodos de operaciones matemáticas
         public double suma(){
         return num1 + num2;
         }
       
         public double resta(){
         return num1 - num2;
         }
         public double multiplicacion(){
         return num1 * num2;
         }
         
             //Metodo para la division
       public double division(){
        if (num2 == 0){
            
            System.out.println("Error: no se puede dividir entre cero.");
        }
        
        return num1 / num2;
    }
         }
         

     
   
