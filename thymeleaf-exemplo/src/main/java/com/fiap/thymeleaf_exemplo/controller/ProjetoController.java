package com.fiap.thymeleaf_exemplo.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.fiap.thymeleaf_exemplo.model.Projeto;

@Controller
public class ProjetoController {
	
	@GetMapping("/projetos")
	public String listarProjetos(Model model) {
		// lista de projetos mockada (em um sistema real viria de um banco de dados)
		List<Projeto> lista = Arrays.asList (
				new Projeto("Sistemas de Vendas", "Loja Arapuca", "Em andamento"),
				new Projeto("App de entregas", "Delivery Voando", "Concluído"),
				new Projeto("Plataforma EAD", "FIAP", "Em andamento")
				);
		
		// adiciona lista ao model para ser acessada na view
		model.addAttribute("projetos", lista);
		
		// retorna o nome da template Thymeleaf (lista-projetos.html)
		return "lista-projetos";
				
	}
}
