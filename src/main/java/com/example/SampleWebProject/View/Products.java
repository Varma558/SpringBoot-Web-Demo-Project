package com.example.SampleWebProject.View;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
@Entity
public class Products {
    public Products() {
    }
    @Id
    private int PrdId;
    private String PrdName;
    private int Price;
}
