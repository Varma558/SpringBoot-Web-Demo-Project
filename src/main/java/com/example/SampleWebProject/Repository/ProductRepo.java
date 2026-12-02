package com.example.SampleWebProject.Repository;
import com.example.SampleWebProject.View.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepo extends JpaRepository<Products,Integer> {

}
