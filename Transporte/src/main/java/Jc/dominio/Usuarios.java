package Jc.dominio;

public class Usuarios {

	//Definicion de atributos

	private String Usuario;
	private String Cedula;
	private String Edad;
	private String Ruta;
	private String Registro_de_pago;
	private String Estado;

	//Metodo constructor

	public Usuarios(String usuario, String cedula, int edad, String ruta, String registro_de_pago, String estado) {
		this.Usuario = usuario;
		this.Cedula = cedula;
		this.Edad = String.valueOf(edad);
		this.Ruta = ruta;
		this.Registro_de_pago = registro_de_pago;
		this.Estado = estado;
	}


	// Segundo constructor para cuando todos los datos llegan como String (DB y JSON)
	 public Usuarios(String usuario, String cedula, String edad, String ruta, String registro_de_pago, String estado) {
		this.Usuario = usuario;
		this.Cedula = cedula;
		this.Edad = edad;
		this.Ruta = ruta;
		this.Registro_de_pago = registro_de_pago;
		this.Estado = estado;
	}


		//Metodo constructor 3 (5 Strings - usado por DB y JSON)
	public Usuarios(String usuario, String cedula, String edad, String ruta, String registro_de_pago) {
		this.Usuario = usuario;
		this.Cedula = cedula;
		this.Edad = edad;
		this.Ruta = ruta;
		this.Registro_de_pago = registro_de_pago;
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

	public String getEstado() {
		return this.Estado;
	}

}
