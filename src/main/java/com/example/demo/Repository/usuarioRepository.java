package com.example.demo.Repository;

public interface usuarioRepository extends JpaRepository<usuario, Long> {
    Optional<usuario> findByDni(String dni)
}
