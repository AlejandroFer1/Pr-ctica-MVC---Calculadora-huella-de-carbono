package model;

public class conversor {

	
	

	public double calcularSemanal(String transporte, double kmDiarios, double diasSemanales){
		double resultado=0;
		switch (transporte) {
		case "COCHE": 
			resultado=0.21*kmDiarios*diasSemanales;
		break;
		case "AUTOBUS":
			resultado=0.10*kmDiarios*diasSemanales;
			break;
		case "TREN": 
			resultado=0.04*kmDiarios*diasSemanales;
		break;
		case "BICI": 
			resultado=0;
		break;
		case "PIE": 
			resultado=0;
		break;
		}
		return resultado;
		
	
	}
	
	public String clasificarImpacto(double resultado) {
		String impacto;
		if(resultado<=5) {
			impacto="Bajo";
		}
		else if(resultado<=15) {
			impacto="medio";
		}
		else {
			impacto="alto";
		}
		return impacto;
	}
	public String proponerCompensacion(double resultado) {
		double arboles=Math.round(resultado/0.40);
		double kmBici=Math.round(resultado/0.21);
		String arboleskm=("Tienes que plantar "+ arboles +" arboles o recorrer "+ kmBici +" km en bici esta semana");
		
		
		return arboleskm;
	}
	
	
	
}
