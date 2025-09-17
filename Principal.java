package DesafioModificadoresdeAcesso;

public class Principal {
public static void main(String[] args) {
	
	Estado estado = new Estado("Rio de Janeiro", "RJ");
	Cidade cidade = new Cidade("Bangu", estado);
	Endereco endereco = new Endereco("Avenida Cônego de Vasconcelos", 323, "Bangu", "21810-011", cidade);
	
	System.out.println(endereco);
}
}
