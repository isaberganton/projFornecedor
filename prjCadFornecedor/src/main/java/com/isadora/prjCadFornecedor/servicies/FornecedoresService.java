package com.isadora.prjCadFornecedor.servicies;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.isadora.prjCadFornecedor.entities.Fornecedores;
import com.isadora.prjCadFornecedor.repositories.FornecedoresRepository;

@Service
public class FornecedoresService {
	private final FornecedoresRepository fornecedoresRepository;

	public FornecedoresService(FornecedoresRepository fornecedoresRepository) {
		this.fornecedoresRepository = fornecedoresRepository;
	}

	// função para salvar os produtos no banco
	public Fornecedores salvarFornecedor(Fornecedores Fornecedor) {
		return fornecedoresRepository.save(Fornecedor);
	}
	
	// buscar produto pelo id
		public Fornecedores getFornecedoresById(Long id) {
			return fornecedoresRepository.findById(id).orElse(null);
		}

		// buscar todos os produtos
		public List<Fornecedores> getAllFornecedores() {
			return fornecedoresRepository.findAll();
		}

		// excluir os produtos na tabela
		public void deletarFornecedores(Long id) {
			fornecedoresRepository.deleteById(id);
		}
		// criando a função de update do produto
		public Fornecedores updateFornecedor(Long id, Fornecedores fornecedorAtualizado) {

			// procurar o produto a ser atualizado pelo id
			Optional<Fornecedores> FornecedoresOptional = fornecedoresRepository.findById(id);
			if (FornecedoresOptional.isPresent()) {
				// atualizo
				Fornecedores fornecedor = FornecedoresOptional.get();
				fornecedor.setcnpj(fornecedorAtualizado.getCnpj());
				fornecedor.setemail(fornecedorAtualizado.getemail());
				fornecedor.setfone(fornecedorAtualizado.getfone());
				fornecedor.setendereco(fornecedorAtualizado.getendereco());
				fornecedor.setinscricaoEstadual(fornecedor.getinscricaoEStadual());
				fornecedor.setnomeFantasia(fornecedor.getnomeFantasia());
				fornecedor.setrazaoSocial(fornecedorAtualizado.getrazaoSocial());
				return fornecedoresRepository.save(fornecedor);
			} else {
				return null;

			}
		}

		public List<Fornecedores> buscarporRazaoSocial(String razaoSocial) {
			return fornecedoresRepository.findByRazaoSocialContaining(razaoSocial);
		}

		public List<Fornecedores> buscarpornomeFantasia(String nomeFantasia) {
			return fornecedoresRepository.findByNomeFantasiaContaining(nomeFantasia);
		}

		public List<Fornecedores> buscarporcnpj(String cnpj) {
			return fornecedoresRepository.findByCnpjContaining(cnpj);
		}

		public List<Fornecedores> buscarporendereco(String endereco) {
			return fornecedoresRepository.findByEnderecoContaining(endereco);
		}

		public List<Fornecedores> buscarporfone(String fone) {
			return fornecedoresRepository.findByFoneContaining(fone);
		}

		public List<Fornecedores> buscarporinscricaoeEstadual(String inscricaoEstadual) {
			return fornecedoresRepository.findByInscricaoEstadualContaining(inscricaoEstadual);
		}



}
