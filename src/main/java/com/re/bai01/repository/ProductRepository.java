import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Tìm kiếm sản phẩm chuẩn xác theo:
     * 1. Đúng danh mục (Category)
     * 2. Giá nhỏ hơn hoặc bằng mức giá yêu cầu (PriceLessThanEqual)
     * 3. Số lượng tồn kho lớn hơn một mức nhất định (StockQuantityGreaterThan)
     */
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer minStock
    );
}