package industria;

public class Maquina {
	 String nome;
	 String status;
	 String setor;
	
	public  String getNome() {
		return nome;
		
	}public void setNome(String nome) {
		if(nome!=null && !nome.trim().isEmpty()) {
			this.nome = nome;
	}else{
		System.out.println("O nome  não pode ser Vazio.");	
	  }
	}
	
	
	public String getSetor() {
		return setor;
	 }
	
	public void setSetor(String setor) {
	   if(setor!=null  && !setor.trim().isEmpty()) {
		 this.setor = setor;
	}else{
	     System.out.println("O setor não pode ser Vazio.");	
	  }  
     } 
	
	public String getStatus() {
		return status;
	 }
	
	public void setStatus(String status) {
	   if(status!=null && !status.trim().isEmpty()) {
		 this.status = status;
	}else{
	     System.out.println("O status não pode ser Vazio.");	
	  }  
     } 
	
	
	
	
	
	
	}
	  
		  
	

