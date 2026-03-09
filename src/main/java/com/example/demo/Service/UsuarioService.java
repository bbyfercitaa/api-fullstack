package com.example.demo.Service;

@Service
public class UsuarioService {
    @Autowired
    private usuarioRepository Repository;

    public List<usuario> findAll(){
        return repository.findAll();
    }

    public Optional<usuario> findByDni(String dni) {
        return repository.findByDni(dni);
    }

    public void deleteBydni(String dni) {
        repository.deleteBydni(dni);
    }
}
