import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.domain.respository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<Product>> = repository.getProducts()
}

class GetProductByIdUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: String): Product? = repository.getProductById(id)
}
