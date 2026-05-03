/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaactividad;
import java.lang.String;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class JavaActividad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       tresIguales();
  
    }
    
    
    public static void tresIguales()
    {
      Scanner entrada = new Scanner(System.in);
       System.out.println("Bienvenido al juego tres iguales");
      //Objetos
       String[] objetos = {"O", "T", "Y", "X"};
      //Tamaño de el tablero
      int n = 4;
      
      int aciertos = 0;
      int puntos = 0;
      int oro = 300;
      int espada = 2250;
      int caliz = 50000;
      int bandera = 0;
      
      boolean valido = false;
        System.out.println("Presione 1-jugar");
        System.out.println("Presione 2-salir");
        String respuesta = entrada.nextLine();
        
        valido = procesarRespuesta(respuesta);
      
        //Validamos respuesta
        while(!valido)
        {
              System.out.println("Por favor ingrese una opcion valida , 1 o 2");
         System.out.println("Presione 1-jugar");
        System.out.println("Presione 2-salir");
        respuesta = entrada.nextLine();
        valido = procesarRespuesta(respuesta);
        
        }
        
        
        if(respuesta.equals("1"))
        {
            boolean salir = false;
            
          do
          {
              
            aciertos = 0;
             String[][] matriz = generarTableroV2(n,objetos);
      String[][] tabla = {
    {"?", "?", "?","?"},
    {"?", "?", "?","?"},
    {"?", "?", "?","?"},
    {"?", "?", "?","?"}
};
     
      imprimir(tabla);
      
      
      while(aciertos < 3)
      {
        //Usuario ingresa una fila
        System.out.println("Ingrese una fila");
      
        String fila = entrada.nextLine();
        valido = validar(fila);
          
        if(!valido)
        {
         do
         {
            System.out.println("Ingrese una fila valida");
            fila = entrada.nextLine();
            valido = validar(fila);
           
         }while(!valido);
        }
        
        System.out.println("fila:"+ fila);
        
        //Usuario ingresa una columna
        System.out.println("Ingrese una columna");
        valido = false;
        String columna = entrada.nextLine();
        valido = validar(columna);
          
        if(!valido)
        {
            //Validar la respuesta
         do
         {
            System.out.println("Ingrese una columna valida");
            columna = entrada.nextLine();
            valido = validar(columna);
           
         }while(!valido);
        }
        
        System.out.println("fila:"+ columna);
        System.out.println("Todo bien");
        
        
       int posFila = Integer.parseInt(fila);
       int posColumna = Integer.parseInt(columna);
       String seleccion = matriz[posFila][posColumna];   
       ingresarElementoTabla(seleccion,posFila,posColumna, tabla); 
       imprimir(tabla);
       aciertos++;
      }
      
              //Confirmar si gano algun premio
              puntos += verificarPremio(tabla,oro,espada,caliz,bandera);
              //Mostrar Puntaje
              System.out.println("Puntaje actual: "+ Integer.toString(puntos));
              //Preguntar si quiere seguir jugando
        System.out.println("Presione 1-Volver a jugar");
        System.out.println("Presione 2-salir");
        respuesta = entrada.nextLine(); 
        valido = procesarRespuesta(respuesta);
        //Validar la respuesta
        while(!valido)
        {
             System.out.println("ERROR, ingrese opcion 1 o 2");
          System.out.println("Presione 1-Volver a jugar");
        System.out.println("Presione 2-salir");
        respuesta = entrada.nextLine(); 
        valido = procesarRespuesta(respuesta);
        
        }
        
        if(respuesta.equals("2"))
        {
         salir = true;
        }
        
          }while(!salir);
        }
        
    }
    
    
    
    
       /*Generar tablero V1, es menos eficiente: Por que? En vez de ir en orden
      y poner aleatoriamente un objeto en la posicion.. estoy pidiendo
      aleatoriamente una posicion y quien sabe a medida que se vaya llenando mi matriz cuantas interacciones voy a generar
      para obtener una posicion libre.*/
    
    private static String[][] generarTableroV1(int n, String[] objetos)
    {
    // Creamos la matriz
    String[][] tablero = new String[n][n];
    Random aleatorio = new Random();   
      
      for(int i = 0; i<objetos.length; i++)
      {
          int cantidad = 0;
          while(cantidad != 3)
          {
            int pos1 = aleatorio.nextInt(tablero.length-1);
            int pos2 = aleatorio.nextInt(tablero.length-1);
              if(tablero[pos1][pos2].isBlank())
              {
                  tablero[pos1][pos2] = objetos[i];
                  cantidad++;
              }
            
          }
      }
      return tablero;
    }
    
    
    
    
   private static String[][] generarTableroV2(int n, String[] objetos) {
    // Cantidad de objetos
    

    // Creamos la matriz
    String[][] tablero = new String[n][n];
    Random aleatorio = new Random();

    int cantOro = 0;
    int cantEspada = 0;
    int cantCaliz = 0;
    int cantBandera = 0;

    
    for (int i = 0; i < tablero.length; i++) {  //filas
        for (int j = 0; j < tablero[i].length; j++) { //columnas
            boolean colocado = false;

            
            while (!colocado) {
                int pos = aleatorio.nextInt(objetos.length);
                String aux = getObjeto(objetos, pos);

                if (aux.equals("O") && cantOro < 4) {
                    tablero[i][j] = aux;
                    cantOro++;
                    colocado = true;
                } else if (aux.equals("T") && cantEspada < 4) {
                    tablero[i][j] = aux;
                    cantEspada++;
                    colocado = true;
                } else if (aux.equals("Y") && cantCaliz < 4) {
                    tablero[i][j] = aux;
                    cantCaliz++;
                    colocado = true;
                } else if (aux.equals("X") && cantBandera < 4) {
                    tablero[i][j] = aux;
                    cantBandera++;
                    colocado = true;
                }
            }
        }
    }

    return tablero; 
}

    
    
    public static String getIndex(String[] l, int pos)
    {
       String retorno = "";
       
       for(int i = 0; i< l.length; i++)
       {
         if(i == pos)
         {
           retorno = l[i];
           break;
         }
       }
       
       return retorno;
    }

    private static String getObjeto(String[] objetos, int pos) {
       String retorno  = null;
       for(int i= 0 ; i<objetos.length; i++)
       {
           if(i==pos)
           {
               retorno = objetos[i];
           }
       }
       return retorno; 
    }
    
    public static void imprimir(String[][] matriz)
    {
   // Imprimir encabezado de columnas
System.out.print("   "); 
for (int col = 0; col < matriz[0].length; col++) {
    System.out.print(" "+col + " ");
}
System.out.println();

// Imprimir cada fila
for (int fila = 0; fila < matriz.length; fila++) {
    System.out.print(fila + "  "); // Índice de la fila
    for (int col = 0; col < matriz[fila].length; col++) {
        System.out.print(" " + matriz[fila][col] + " ");
    }
    System.out.println();
}
}

    private static boolean validar(String nextLine) {
       
        boolean ok = true;
        if(contieneLetras(nextLine))
        {
         return false;      
        }
        
        int numero = Integer.parseInt(nextLine);
        
        if(numero < 0 || numero > 3)
        {
         ok = false;
        }
        return ok;
    }

    private static boolean contieneLetras(String nextLine) {
       boolean ok = false;
        String letras = "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
       
       for(int i=0;i<nextLine.length() && !ok; i++)
       {
           char iAux = nextLine.charAt(i);
           for(int j = 0; j<letras.length();j++)
           {
            char jAux = letras.charAt(j);
            
            if(iAux == jAux)
            {
              ok = true;
              break;
            }
           }
       }
       
       return ok;
    }

    private static void ingresarElementoTabla(String seleccion, int posFila, int posColumna, String[][] tabla) {
       for(int i = 0; i<tabla.length;i++)
       {
           for(int j = 0; j<tabla[i].length;j++)
           {
             if(i == posFila && j == posColumna)
             {
                 tabla[i][j] = seleccion;
             }
           }
       }
    }

    private static boolean procesarRespuesta(String respuesta) {
       if(contieneLetras(respuesta))
       {
         return false;
       }
       
       int  numero = Integer.parseInt(respuesta);
       if(numero < 0 || numero > 2)
       {
         return false;
       }
       
       return true;
    }

    private static int verificarPremio(String[][] tabla, int oro, int espada,int caliz,int bandera) {
        
      //cantidad 
      int cantOro = 0;
      int cantEspada = 0;
      int cantCaliz = 0;
      int cantBandera = 0;
      
      //Valor de retorno
      int retorno = 0;
      
        //recorremos el tablero
        for(int i = 0; i<tabla.length;i++)
        {
         for(int j = 0; j<tabla[i].length;j++)
         {
             if(tabla[i][j].equals("O"))
             {
              cantOro++;
             }
             else if(tabla[i][j].equals("T"))
             {
              cantEspada++;
             }
             else if(tabla[i][j].equals("Y"))
             {
              cantCaliz++;
             }
             else if(tabla[i][j].equals("X"))
             {
              cantBandera++;
             }
             
             
         }
        }
       
        
        //Verificamos sí salio el valor de algun premio 
        if(cantOro == 3)
        {
         retorno = oro;
        }
        if(cantEspada == 3)
        {
         retorno = espada;
        }
        if(cantCaliz == 3)
        {
         retorno = caliz;
        }
        if(cantBandera == 3)
        {
         retorno = bandera;
        }
      
      
      return retorno;
    }

    private static boolean procesarOpcion(String respuesta) {
       if(contieneLetras(respuesta))
       {
         return false;
       }
       
       int  numero = Integer.parseInt(respuesta);
       if(numero < 0 || numero > 4)
       {
         return false;
       }
       
       return true;
    }


    }

