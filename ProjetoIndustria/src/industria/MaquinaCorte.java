package industria;

public class MaquinaCorte extends Maquina{
	private String tipoCorte;
	

    public String getTipoCorte() {
        return tipoCorte;
    }
	
    public void setTipoCorte(String tipoCorte) {
      if (tipoCorte != null && !tipoCorte.trim().isEmpty()) {
         this.tipoCorte = tipoCorte;
      } else {
          System.out.println("O corte não pode ser vazio.");
        }
      }
    
    public void exibirDadosCorte() {
        System.out.println("Nome: " + getNome());
        System.out.println("Status: " + getStatus());
        System.out.println("Setor: " + getSetor());
        System.out.println("Tipo de corte: " + getTipoCorte());
    }
}
