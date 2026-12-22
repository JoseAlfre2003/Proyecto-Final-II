package Jc.dominio;

public class Usuarios {

	//Definicion de atributos

	private String Usuario;
	private String Cedula;
	private String Edad;
	private String Ruta;
	private String Registro_de_pago;

	//Metodo constructor

	public Usuarios(String Usuario, String Cedula, String Edad, String Ruta, String Registro_de_pago) {

		this.Usuario = Usuario;
		this.Cedula = Cedula;
		this.Edad = Edad;
		this.Ruta = Ruta;
		this.Registro_de_pago = Registro_de_pago;

	}

	//Metodo para acceder a los atributos

	public String getUsuario() {
		return this.Usuario;
	}

	public String getCedula() {
		return this.Cedula;
	}

	public String getEdad() {
		return this.Edad;
	}

	public String getRuta() {
		return this.Ruta;
	}

	public String getRegistro_de_pago() {
		return this.Registro_de_pago;
	}

}
