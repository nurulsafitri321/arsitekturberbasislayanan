package nurul.com.produk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nurul.com.produk.model.Produk;
import nurul.com.produk.repository.ProdukRepository;

@Service
public class ProdukService {

    @Autowired
    private ProdukRepository produkRepository;

    // CREATE
    public Produk createProduk(Produk produk) {
        return produkRepository.save(produk);
    }

    // READ ALL
    public List<Produk> getAllProduk() {
        return produkRepository.findAll();
    }

    // READ BY ID
    public Optional<Produk> getProdukById(Long id) {
        return produkRepository.findById(id);
    }

    // UPDATE
    public Produk updateProduk(Long id, Produk updatedProduk) {

        return produkRepository.findById(id).map(produk -> {

            produk.setNama(updatedProduk.getNama());
            produk.setSatuan(updatedProduk.getSatuan());
            produk.setHarga(updatedProduk.getHarga());

            return produkRepository.save(produk);

        }).orElseThrow(() ->
            new RuntimeException("Produk tidak ditemukan dengan id: " + id)
        );
    }

    // DELETE
    public void deleteProduk(Long id) {
        produkRepository.deleteById(id);
    }
}