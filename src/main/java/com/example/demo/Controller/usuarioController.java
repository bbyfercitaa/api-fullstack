package com.example.demo.Controller;

@RestController
@RequestMapping("api/usuarios")
public class usuarioController {
    @Autowired
    private UsuarioService Service;

    @GetMapping 
    public ResponseEntity<List<usuario>> getAll(){
        return ResponseEntity.ok(service.findAll)
    }

    @GetMapping 
    public ResponseEntity<usuario> getByDni(@PatchVariable String dni){
        return service.findByDni(dni)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<usuario> create(@Valid @RequestBody Usuario usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(usuario));
    }

    @PutMapping("/{dni}")
    public ResponseEntity<usuario> update (@PatchVariable String dni){
        return service.findByDni(dni)
    }
}
