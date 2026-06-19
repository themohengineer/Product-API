package net.M7M.dataaccess.repository.product;

import net.M7M.dataaccess.entity.product.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface ColorRepository extends JpaRepository<Color, Long> {
}
