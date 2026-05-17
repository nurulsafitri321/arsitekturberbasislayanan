package nurul.com.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import nurul.com.produk.model.Produk;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    // JpaRepository sudah menyediakan fungsi standar seperti save, findAll, dan findById
}

