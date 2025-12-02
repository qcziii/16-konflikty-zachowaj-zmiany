package pl.kurs.shop.product;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Product {

    /** Assigned by hand (see data.sql), not generated. */
    @Id
    private Long id;

    private String name;

    private BigDecimal price;

    private int stock;

    private String category;

    protected Product() {
    }

    public Product(Long id, String name, BigDecimal price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }
}
