package com.tkm.SistemaSegurosApplication.Controller;

import com.tkm.SistemaSegurosApplication.Entity.Cliente;
import com.tkm.SistemaSegurosApplication.Service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteService clienteService;

    // Construtor: instancia o service manualmente (sem @Autowired)
    public ClienteController() {
        this.clienteService = new ClienteService();
    }

    // ✅ GET - Listar todos os clientes
    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteService.listarTodos();
    }

    // ✅ GET - Buscar cliente por ID
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable int id) {
        return clienteService.buscarPorId(id);
    }

    // ✅ POST - Cadastrar novo cliente
    @PostMapping
    public String cadastrarCliente(@RequestBody Cliente cliente) {
        clienteService.salvarCliente(cliente);
        return "Cliente cadastrado com sucesso!";
    }

    // ✅ PUT - Atualizar cliente existente
    @PutMapping("/{id}")
    public String atualizarCliente(@PathVariable int id, @RequestBody Cliente cliente) {
        cliente.setId(id);
        clienteService.atualizarCliente(cliente);
        return "Cliente atualizado com sucesso!";
    }

    // ✅ DELETE - Excluir cliente
    @DeleteMapping("/{id}")
    public String excluirCliente(@PathVariable int id) {
        clienteService.excluirCliente(id);
        return "Cliente excluído com sucesso!";
    }

    // ✅ GET - Listar apenas clientes VIP
    @GetMapping("/vip")
    public List<Cliente> listarClientesVip() {
        return clienteService.recuperarClientesVip();
    }
}
