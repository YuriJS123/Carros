import java.util.Scanner;

public class Carros{
   public static void main(String[] args) {
      Scanner Scanner = new Scanner(System.in);
      String username = "lol"; //nome
      String password = "123"; //senha

      System.out.print("Digite o nome de usuário: ");
      String inputUsername = Scanner.nextLine();

      System.out.print("Digite a senha: ");
      String inputPassword = Scanner.nextLine();
     
     
      if(inputUsername.equals(username) && inputPassword.equals(password)) {
         System.out.println("Login bem sucedido.");
      } else {
         System.out.println("Nome de usuário ou senha incorretos.");
         return;
      } 
      
      //Scanner.close();
   
  
      Scanner myObj = new Scanner(System.in);
      String UserName;
      System.out.print("Bem vindo ao luxcarros!\n");
      System.out.print("Aperte enter para continuar!\n");
      UserName = myObj.nextLine();
     

     Scanner menu = new Scanner (System.in);
     {
       System.out.print("|--Marcas de Carros--|\n");
       System.out.print("|--------------------|\n");
       System.out.print("|  Marca 1 - BMW     |\n");
       System.out.print("|  Marca 2 - FIAT    |\n");
       System.out.print("|  Marca 3 - NISSAN  |\n");
       System.out.print("|  Marca 4 - FORD    |\n");
       System.out.print("|  Sair  5           |\n");
       System.out.print("|--------------------|\n");
       System.out.print("|  Digite uma opcão: |\n");
       System.out.print("|--------------------|\n");
       
       
       int marca = menu.nextInt();
       if (marca == 5) {
           System.out.print("\nAté logo!");
           menu.close();
       }
        //switch (opcao) {
           //case 1:
               //System.out.print("\nOpção Carro novo\n");
               //break;
           
           //case 2:
               //System.out.print("\nVoce Finalizou o Atendimento\n");
               //break;
               
           //default:
           //System.out.print("\nOpção Invalida!");
           //break;
         //}
         
       Scanner lol = new Scanner (System.in);
       {
           switch (marca){
               
          case 1:
          System.out.print("|----------------------Modelos de BMW-----------------------|\n");
          case 2:
          System.out.print("|-----------------------------------------------------------|\n");
          System.out.print("|Modelo 1 - BMW. Série 3 a partir de R$ 279.950.            |\n"); 
          System.out.print("|Modelo 2 - BMW. X1 a partir de R$ 269.950.                 |\n"); 
          System.out.print("|Modelo 3 - BMW. Série 1.6 versões a partir de R$ 272.950.  |\n");
          System.out.print("|Modelo 4 - BMW. X6 a partir de R$ 662.950.                 |\n");
          System.out.print("|Modelo 5 - BMW. X3 a partir de R$ 397.950.                 |\n");
          System.out.print("|-----------------------------------------------------------|\n");
          System.out.print("| Escolha um Modelo:                                        |\n");                              
          break;
            
               case 20:
                
          System.out.print("|---------------------Modelos da FIAT-----------------------|\n");
          System.out.print("|-----------------------------------------------------------|\n");
          System.out.print("|Modelo 1 - Fiat Strada a partir de R$ 77.324.              |\n");
          System.out.print("|Modelo 2 - Fiat Toro a partir de R$ 118.396.               |\n");
          System.out.print("|Modelo 3 - Fiat Argo a partir de R$ 77.874.                |\n");
          System.out.print("|Modelo 4 - Fiat Mobi a partir de R$ 45.403.                |\n");
          System.out.print("|Modelo 5 - Fiat Fiorino a partir de R$ 103.378.            |\n");
          System.out.print("|-----------------------------------------------------------|\n");
          System.out.print("| Escolha um Modelo:                                        |\n");
          break;
          
               case 30:
                   
          System.out.print("|---------------------Modelos da NISSAN---------------------|\n");
          System.out.print("|-----------------------------------------------------------|\n");
          System.out.print("|Modelo 1 - Nissan Sentra:preço inicial de R$160.290.       |\n");
          System.out.print("|Modelo 2 - Nissan Frontier: preço inicial de R$246.490.    |\n");
          System.out.print("|Modelo 3 - Nissan Versa: preço a partir de R$86.490.       |\n");
          System.out.print("|Modelo 4 - Nissan Kicks Preço inicial. R$114.190.          |\n");
          System.out.print("|Modelo 5 - NISSAN LEAF B12P 40 ELÉTRICO preço R$301.490    |\n");
          break;


          }     
           }
       int carro = lol.nextInt();
      
       
       switch (carro){
           case 1:
               if (carro ==1){
           System.out.print("Voce Escolheu o modelo BMW. Série 3.14!\n");}
               
               case 2:
               if (carro ==2){
           System.out.print("Voce escolheu o modelo Modelo 2 - BMW. X1\n");
        }
        Scanner cor = new Scanner (System.in);
        {
          System.out.print("|------Pinturas-----|\n");
          System.out.print("|-------------------|\n");
          System.out.print("|Cor 1 -    Vermelho|\n"); 
          System.out.print("|Cor 2 -    Branco  |\n"); 
          System.out.print("|Cor 3 -    Azul    |\n");
          System.out.print("|Cor 4 -    Preto   |\n");
          System.out.print("|Opção 6 -  Sair    |\n");
          System.out.print("|-------------------|\n");
          System.out.print("|Escolha uma cor:   |\n");                              
       }
       
       int car = lol.nextInt();
       if (carro ==6){
           System.out.print("\nAte logo!");
           cor.close();
       }
        break;       
               
               
               
       }

     }
     
   } 
}