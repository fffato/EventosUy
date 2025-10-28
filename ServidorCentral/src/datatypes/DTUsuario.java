package datatypes;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTUsuario {
	private String nickname;
	private String nombre;
	private String mail;
	private String password;
	private String img;

	public String getImg() {
		return img;
	}

    public DTUsuario() {}

	public DTUsuario(String nickname, String nombre, String mail, String password, String img) {
		this.nickname = nickname;
		this.nombre = nombre;
		this.mail = mail;
		this.password = password;
		this.img = img;

	}

	public String getNickname() {
		return this.nickname;
	}

	public String getNombre() {
		return this.nombre;
	}

	public String getMail() {
		return this.mail;
	}

	public String toString() {
		return this.nickname;
	}

	public String getPassword() {
		return password;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setImg(String img) {
		this.img = img;
	}

}
