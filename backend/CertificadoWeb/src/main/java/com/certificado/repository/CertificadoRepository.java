package com.certificado.repository;

import com.certificado.modelo.Certificado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificadoRepository extends JpaRepository<Certificado, Long> {

    Optional<Certificado> findByCodigo(String codigo);

    List<Certificado> findByNombreCompletoContainingIgnoreCase(String nombre);

    List<Certificado> findByDniContaining(String dni);

    @Query("SELECT MAX(c.id) FROM Certificado c")
    Long findMaxId();

    @Query("SELECT c FROM Certificado c WHERE " +
           "LOWER(c.nombreCompleto) LIKE LOWER(CONCAT('%', :termino, '%')) OR " +
           "c.dni LIKE CONCAT('%', :termino, '%') OR " +
           "c.codigo LIKE CONCAT('%', :termino, '%')")
    List<Certificado> buscar(@Param("termino") String termino);
}
