package com.isadora.prjCadFornecedor.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TbFornecedores")
public class Fornecedores {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String razaoSocial;
	private String nomeFantasia;
	private String cnpj;
	private String endereco;
	private String fone;
	private String email;
	private String inscricaoEstadual;

	public Fornecedores() {
	}

	public Fornecedores(Long id, String razaoSocial, String nomeFantasia, String cnpj, String endereco, String fone,
			String email, String inscricaoEstadual) {
		this.id = id;
		this.razaoSocial = razaoSocial;
		this.nomeFantasia = nomeFantasia;
		this.cnpj = cnpj;
		this.endereco = endereco;
		this.fone = fone;
		this.email = email;
		this.inscricaoEstadual = inscricaoEstadual;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getrazaoSocial() {
		return razaoSocial;
	}

	public void setrazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public String getnomeFantasia() {
		return nomeFantasia;
	}

	public void setnomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setcnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getendereco() {
		return endereco;
	}

	public void setendereco(String endereco) {
		this.endereco = endereco;
	}
	public String getfone() {
		return fone;
	}
	public void setfone(String fone) {
		this.fone = fone;
	}
	public String getemail() {
		return email;
	}
	public void setemail(String email) {
		this.email = email;
	}
	public String getinscricaoEStadual() {
		return inscricaoEstadual;
	}
	public void setinscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}
}