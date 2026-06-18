package repository;

import domain.Cliente;
import java.util.Optional;

public interface ClienteRepository {
    
    Optional<Cliente> findByCpf(String cpf);
}
