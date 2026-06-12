package industria;

public class MaquinaSolda extends Maquina{
	private String tipoSolda; 
	
    public String getTipoSolda() {
        return tipoSolda;
    }
	
    public void setTipoSolda(String tipoSolda) {
      if (tipoSolda != null && !tipoSolda.trim().isEmpty()) {
         this.tipoSolda = tipoSolda;
      } else {
          System.out.println("A solda não pode ser vazia.");
        }
      }

    
    public void exibirDadosSolda() {
        System.out.println("Nome: " + getNome());
        System.out.println("Status: " + getStatus());
        System.out.println("Setor: " + getSetor());
        System.out.println("Tipo de solda: " + getTipoSolda());
    }

}



	
	



