package com.fiap.thymeleaf_exemplo.model;

//classe que representa um projeto
public class Projeto {
	
	private String nome;
	private String cliente;
	private String status;
	
	//construtor
	public Projeto(String nome, String cliente, String status) {
		super();
		this.nome = nome;
		this.cliente = cliente;
		this.status = status;
	}
	
	//getter e setter
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
	
}