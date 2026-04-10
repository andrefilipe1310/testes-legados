package com.poc.util;

import org.mindrot.jbcrypt.BCrypt;

public class HashTool {

	public static void main(String[] args) {
		// Uso rapido:
		//   java com.poc.util.HashTool senha123
		// Se nenhum argumento for passado, usa "senha123" como senha padrao.
		String senha = (args != null && args.length > 0) ? args[0] : "senha123";

		// Custo 10: equilibrio entre seguranca e desempenho para a POC.
		System.out.println(BCrypt.hashpw(senha, BCrypt.gensalt(10)));

	}

}
