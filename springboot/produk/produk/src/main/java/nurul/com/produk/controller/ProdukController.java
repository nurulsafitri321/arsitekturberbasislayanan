package nurul.com.produk.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nurul.com.produk.model.Produk;
import nurul.com.produk.service.ProdukService;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

    @Autowired
    private ProdukService produkService;

    // CREATE
    @PostMapping
    public ResponseEntity<Produk> createProduk(@RequestBody Produk produk) {
        return ResponseEntity.ok(produkService.createProduk(produk));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Produk>> getAllProduk() {
        return ResponseEntity.ok(produkService.getAllProduk());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Produk> getProdukById(@PathVariable Long id) {
        return produkService.getProdukById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Produk> updateProduk(
            @PathVariable Long id,
            @RequestBody Produk produk) {

        return ResponseEntity.ok(
                produkService.updateProduk(id, produk)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduk(@PathVariable Long id) {

        produkService.deleteProduk(id);

        return ResponseEntity.noContent().build();
    }
}