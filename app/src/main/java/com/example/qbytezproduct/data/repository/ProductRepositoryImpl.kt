
import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.domain.respository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductRepositoryImpl : ProductRepository {

    override fun getProducts(): Flow<List<Product>> = flow {
        emit(ProductDataSource.getProducts())
    }

    override suspend fun getProductById(id: String): Product? {
        return ProductDataSource.getProducts().find { it.id == id }
    }
}
