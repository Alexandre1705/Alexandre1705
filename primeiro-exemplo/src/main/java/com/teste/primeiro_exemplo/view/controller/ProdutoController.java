package com.teste.primeiro_exemplo.view.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.primeiro_exemplo.services.ProdutoService;
import com.teste.primeiro_exemplo.share.ProdutoDTO;
import com.teste.primeiro_exemplo.view.model.ProdutoRequest;
import com.teste.primeiro_exemplo.view.model.ProdutoResponse;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController //Nosso controlador
@RequestMapping("/api/produtos")
public class ProdutoController {
    //pedir o controller
    @Autowired
    private ProdutoService produtoService;


    /**
     * Consultar por todos os produtos
     * @return
     */
    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> obterTodos() {
        List<ProdutoDTO> produtos = produtoService.obterTodos();
        
        ModelMapper mapper = new ModelMapper();

        List<ProdutoResponse> resposta = produtos.stream()
        .map(produtoDto -> mapper.map(produtoDto, ProdutoResponse.class))
        .collect(Collectors.toList());

        return new ResponseEntity<>(resposta, HttpStatus.OK);        
    }
    
    /**
     * Obter registros
     * Obter por {id}
     * @PathVariable Integer = meu caminho, /{id}
     * "Integer id" = é o valor que eu coloquei no meu caminho 
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<Optional<ProdutoResponse>> obterPorId(@PathVariable Integer id) {
       
        Optional<ProdutoDTO> dto = produtoService.obterPorId(id);
       
        ProdutoResponse produto = new ModelMapper().map(dto.get(), ProdutoResponse.class);
       
        return new ResponseEntity<>(Optional.of(produto), HttpStatus.OK);
    }
    

    /**
     * Incluir
     * O @RequestBody, pega o Json e transforma no nosso Produto
     * No Json os campos precisam estar com o mesmo nome do model
     * O Produto (é o meu model - são as minhas variaveis)
     * @param produto
     * @return
     */
    @PostMapping
    public ResponseEntity<ProdutoResponse> adicionar (@RequestBody ProdutoRequest produtoReq) {
        ModelMapper mapper = new ModelMapper();

        ProdutoDTO produtoDto = mapper.map(produtoReq, ProdutoDTO.class);

        produtoDto = produtoService.adicionar(produtoDto);

        //status Code ttpStatus.CREATED = 201
        return new ResponseEntity<>(mapper.map(produtoDto, ProdutoResponse.class), HttpStatus.CREATED);
    }
    /**
     * Deletar
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar (@PathVariable Integer id){
        produtoService.deletar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * ALterar
     * @param produto
     * @param id
     * @return
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar(@RequestBody ProdutoRequest produtoReq, @PathVariable Integer id) {
        ModelMapper mapper = new ModelMapper();

        ProdutoDTO produtoDto = mapper.map(produtoReq, ProdutoDTO.class);

        produtoDto = produtoService.atualizar(id, produtoDto);

        return new ResponseEntity<>(
            //mapper.map(produtoReq, ProdutoResponse.class),
            mapper.map(produtoDto, ProdutoResponse.class),
            HttpStatus.OK);
    }
}