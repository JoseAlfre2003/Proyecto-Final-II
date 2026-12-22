package Jc.dominio;


public class Institucion {


	// Definicion de atributos
	

	private String Institucion;
	private String Cedula_usuario;
	private String Destino_inicio;
	private String Destino_final;
	private String Horario;


	// Metodo constructor
	

	public Institucion(String Institucion, String Cedula_usuario, String Destino_inicio, String Destino_final, String Horario) {
		this.Institucion = Institucion;
		this.Cedula_usuario = Cedula_usuario;
		this.Destino_inicio = Destino_inicio;
		this.Destino_final = Destino_final;
		this.Horario = Horario;
	}



	// Metodos para acceder a los atributos
	

	public String getInstitucion() {
		return this.Institucion;
	}

	public String getCedula_usuario() {
		return this.Cedula_usuario;
	}

	public String getDestino_inicio() {
		return this.Destino_inicio;
	}

	public String getDestino_final() {
		return this.Destino_final;
	}

	public String getHorario() {
		return this.Horario;
	}
}
