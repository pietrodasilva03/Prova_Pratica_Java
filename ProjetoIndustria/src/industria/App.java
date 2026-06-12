package industria;
public class App {

	public static void main(String[] args) {
		
		System.out.println("=== DADOS DA MAQUINA DE CORTE ===");
		
    MaquinaCorte maquinaCorte = new MaquinaCorte();

		  maquinaCorte.setNome("Cortadora CNC 01");
		  maquinaCorte.setStatus("Corte");
		  maquinaCorte.setSetor("Em operação");
		  maquinaCorte.setTipoCorte("Laser");
		 
		  maquinaCorte.exibirDadosCorte();
		  
		  System.out.println();
		  
		  System.out.println("=== DADOS DA MAQUINA DE SOLDA ===");

	   MaquinaSolda maquinaSolda = new MaquinaSolda();

	       maquinaSolda.setNome("Soldadora MIG 02");
		   maquinaSolda.setStatus("Soldagem");
		   maquinaSolda.setSetor("Disponivel");
		   maquinaSolda.setTipoSolda("MIG");
		  
		   maquinaSolda.exibirDadosSolda();


	
		   
		  

	      

	}

}
