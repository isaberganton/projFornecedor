package com.isadora.prjCadFornecedor.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.isadora.prjCadFornecedor.entities.Fornecedores;
import com.isadora.prjCadFornecedor.servicies.FornecedoresService;

@RestController
@RequestMapping("/fornecedores")
public class FornecedoresController {

	private final FornecedoresService fornecedoresService;

	@Autowired
	public FornecedoresController(FornecedoresService FornecedoresService) {
		this.fornecedoresService = FornecedoresService;
	}

	@PostMapping
	public Fornecedores criarFornecedores(@RequestBody Fornecedores fornecedor) {
		return fornecedoresService.salvarFornecedor(fornecedor);
	}

	// método de busca
	@GetMapping("/{id}")
	public Fornecedores buscarFornecedoresId(@PathVariable Long id) {
		return fornecedoresService.getFornecedoresById(id);
	}

	@GetMapping("/listar")
	public List<Fornecedores> listarTodosFornecedores() {
		return fornecedoresService.getAllFornecedores();
	}

	@DeleteMapping("/id")
	public void deletarFornecedores(@PathVariable Long id) {
		fornecedoresService.deletarFornecedores(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Fornecedores> atualizaFornecedor(@PathVariable Long id, @RequestBody Fornecedores fornecedor){
		Fornecedores atualizado = fornecedoresService.updateFornecedor(id, fornecedor);
		if(atualizado != null) {
			return ResponseEntity.ok(atualizado);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/razaoSocial/{razaoSocial}")
	public List<Fornecedores> buscarporRazaoSocial(@PathVariable String razaoSocial){
		return fornecedoresService.buscarporRazaoSocial(razaoSocial);
	}
	
	@GetMapping("/nomeFantasia/{nomeFntasia}")
	public List<Fornecedores> buscarpornomeFantasia(@PathVariable String nomeFantasia){
		return fornecedoresService.buscarpornomeFantasia(nomeFantasia);
	}
	
	@GetMapping("/cnpj/{cnpj}")
	public List<Fornecedores> buscarporCnpj(@PathVariable String cnpj){
		return fornecedoresService.buscarporcnpj(cnpj);
	}
	@GetMapping("/endreco/{endereco}")
	public List<Fornecedores> buscarporendereco(@PathVariable String endereco){
		return fornecedoresService.buscarporendereco(endereco);
	}
	
	@GetMapping("/fone/{fone}")
	public List<Fornecedores> buscarporfone(@PathVariable String fone){
		return fornecedoresService.buscarporfone(fone);
	}
	@GetMapping("/inscricaoEstadual/{inscricaoEstadual}")
	public List<Fornecedores> buscarporinscricaoEstadual(@PathVariable String inscricaoEstadual){
		return fornecedoresService.buscarporinscricaoeEstadual(inscricaoEstadual);
	}
}	
