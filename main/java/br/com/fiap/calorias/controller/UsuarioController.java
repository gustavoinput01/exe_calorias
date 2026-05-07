package br.com.fiap.calorias.controller;


import br.com.fiap.calorias.dto.UsuarioCadastroDTO;
import br.com.fiap.calorias.dto.UsuarioExibicaoDTO;
import br.com.fiap.calorias.model.Usuario;
import br.com.fiap.calorias.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//URL BAse Para chegar
@RestController
@RequestMapping("/api")
public class UsuarioController {

        @Autowired
        private UsuarioService usuarioService;

        @PostMapping("/usuarios")
        @ResponseStatus(HttpStatus.CREATED)
        public UsuarioExibicaoDTO salvar(@RequestBody UsuarioCadastroDTO usuarioCadastroDTO){
            return usuarioService.salvarUsuario(usuarioCadastroDTO);
        }

        @GetMapping("/usuarios")
        @ResponseStatus(HttpStatus.OK)
        public List<UsuarioExibicaoDTO> listar(){
            return usuarioService.listarTodos();
        }

        @GetMapping("/usuarios/{id}") //ex>>>> http://localhost:8080/api/usuarios/1 << (numero de usuario por ex)
        @ResponseStatus(HttpStatus.OK)
        public ResponseEntity<UsuarioExibicaoDTO> buscarPorId(@PathVariable Long id){
            try {
                return ResponseEntity.ok(usuarioService.buscarPorId(id));
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        }

        @DeleteMapping("/usuarios/{usuarioId}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void excluir(@PathVariable Long usuarioId) {
            usuarioService.excluir(usuarioId);
        }

        @PutMapping("/usuarios")
        @ResponseStatus(HttpStatus.OK)
        public Usuario atualizar(@RequestBody Usuario usuario) {
            return usuarioService.atualizar(usuario);
        }

    }




