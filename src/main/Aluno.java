package main;

public class Aluno extends Usuario {
	
	private double cre;
	private long matricula;
	
	public double getCre() {
		return cre;
	}
	
	public void setCre(double cre) {
		this.cre = cre;
	}

	public long getMatricula() {
		return matricula;
	}

	public void setMatricula(long matricula) {
		this.matricula = matricula;
	}
	
	@Override
	public String toString() {
		return super.toString() + " / CRE: " + cre + " / Matricula: " + matricula;
	}
	
}