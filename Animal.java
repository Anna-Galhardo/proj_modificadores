package Modificadores;

class Animal {
	private String nome;
	private String cor;
	private String tamanho;
	private String peso;
	private String raca;
	
	protected String getNome() {
		return nome;
	}
	protected void setNome() {
		this.nome = nome;
	}
	
	protected String getCor() {
		return cor;
	}
	protected void setCor() {
		this.cor = cor;
	}
	
	protected String getTamanho() {
		return tamanho;
	}
	protected void setTamanho() {
		this.tamanho = tamanho;
	}
	
	protected String getPeso() {
		return peso;
	}
	protected void setPeso() {
		this.peso = peso;
	}
	
	protected String getRaca() {
		return raca;
	}
	protected void setRaca() {
		this.raca = raca;
	}

}
