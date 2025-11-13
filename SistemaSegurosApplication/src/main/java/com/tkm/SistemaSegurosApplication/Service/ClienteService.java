package com.tkm.SistemaSegurosApplication.Service;

import com.tkm.SistemaSegurosApplication.Dao.Repository.ClienteDao;
import com.tkm.SistemaSegurosApplication.Entity.Cliente;

import java.util.List;

public class ClienteService {

    private ClienteDao clienteDao;

    // Construtor: instancia o DAO manualmente (sem @Autowired)
    public ClienteService() {
        this.clienteDao = new ClienteDao();
    }

    // ✅ Recuperar todos os clientes
    public List<Cliente> listarTodos() {
        return clienteDao.listarTodos();
    }

    // ✅ Buscar cliente por ID
    public Cliente buscarPorId(int id) {
        return clienteDao.buscarPorId(id);
    }

    // ✅ Salvar novo cliente
    public void salvarCliente(Cliente cliente) {
        clienteDao.salvar(cliente);
    }

    // ✅ Atualizar cliente existente
    public void atualizarCliente(Cliente cliente) {
        clienteDao.atualizar(cliente);
    }

    // ✅ Excluir cliente
    public void excluirCliente(int id) {
        clienteDao.excluir(id);
    }

    // ✅ Buscar clientes VIP
    public List<Cliente> recuperarClientesVip() {
        List<Cliente> clientesVip = clienteDao.buscarClientesVip();

        // Exemplo de possível validação de negócio:
        for (Cliente cliente : clientesVip) {
            if (!"VIP".equalsIgnoreCase(cliente.getTipo())) {
                System.out.println("Cliente " + cliente.getNome() + " não é VIP — verifique os dados!");
            }
        }

        return clientesVip;
    }
}

