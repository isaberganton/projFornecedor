package com.isadora.prjCadFornecedor.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.isadora.prjCadFornecedor.entities.Fornecedores;

public interface FornecedoresRepository extends JpaRepository<Fornecedores, Long>{

	
	List<Fornecedores> findByRazaoSocialContaining(String razaoSocial); 
	
	List<Fornecedores> findByNomeFantasiaContaining(String nomeFantasia);
	
	List<Fornecedores> findByCnpjContaining(String cnpj);

	List<Fornecedores> findByEnderecoContaining(String endereco);
	
	List<Fornecedores> findByFoneContaining(String fone);
	 
	List<Fornecedores> findByInscricaoEstadualContaining(String inscricaoEstadual);
}
