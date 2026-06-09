package com.teste.primeiro_exemplo.services;

import com.teste.primeiro_exemplo.PrimeiroExemploApplication;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teste.primeiro_exemplo.model.Produto;
import com.teste.primeiro_exemplo.model.exception.ResourceNotFoundException;
import com.teste.primeiro_exemplo.repository.ProdutoRepository;
import com.teste.primeiro_exemplo.share.ProdutoDTO;

@Service
public class ProdutoService {
    private final PrimeiroExemploApplication primeiroExemploApplication;
    @Autowired //substitui a instância consegue utilizar o serviço Repository
    private ProdutoRepository produtoRepository;

    ProdutoService(PrimeiroExemploApplication primeiroExemploApplication) {
        this.primeiroExemploApplication = primeiroExemploApplication;
    }
    
    public List<ProdutoDTO> obterTodos(){
        //Retornar uma lista de produto model
        List<Produto> produtos = produtoRepository.findAll();
        return produtos.stream()
        .map(produto -> new ModelMapper().map(produto, ProdutoDTO.class))
        .collect(Collectors.toList());

    }

    public Optional<ProdutoDTO> obterPorId(Integer id){
        //Obter Optional de Produto pelo (ID)
        Optional <Produto> produto = produtoRepository.findById(id);
        //Se não encontrar lança Exeption
        if(produto.isEmpty()){
            throw new ResourceNotFoundException("Produto com id " + id + " Não emcontrado");
        }   
        //Convertendo o meu Optional de produto em ProdutoDTO
        ProdutoDTO dto = new ModelMapper().map(produto.get(), ProdutoDTO.class);
        //Criando e retornando um optional de produtoDTO
        return Optional.of(dto);
    }

    public ProdutoDTO adicionar(ProdutoDTO produtoDto){
        //Removendo o id para conseguir fazer o cadastro
        produtoDto.setId(null);
        //Criar um objeto de mapeamento
        ModelMapper mapper = new ModelMapper();

        //Converter o nosso ProdutoDto em um Produto
        Produto produto = mapper.map(produtoDto, Produto.class);

        //Salvar o Produto no banco
        produto = produtoRepository.save(produto);
        produtoDto.setId(produto.getId());
        //Retornar o ProdutoDto atualizado
        return produtoDto;
    }
    
    public void deletar(Integer id){
        //Verificar se o produto existe
        Optional<Produto> produto = produtoRepository.findById(id);
        //Se não existir lança uma exception
        if(produto.isEmpty()){
            throw new ResourceNotFoundException("Não foi possível deletar o produto com o id: "+ id +" - Produto não deletado");
        }
        //deleta o produto pelo id
        produtoRepository.deleteById(id);
    }
    /**
     * Método para atualizar o produto na lista
     * @param id do produto
     * @param produto que será atualizado
     * @return Retorna o produto após a atualização da lista
     */
    public ProdutoDTO atualizar(Integer id, ProdutoDTO produtoDto){
     //Passar o id para o produtoDto
        produtoDto.setId(id);
     //Criar um objeto de mapeamento
        ModelMapper mapper = new ModelMapper();
     //Converter o ProdutoDTO em um Produto
        Produto produto = mapper.map(produtoDto, Produto.class);
     //Atualizar o produto no Banco de dados
        produtoRepository.save(produto);
     //Retornar o produtoDto atualizado
        return produtoDto;
        
    }

}
