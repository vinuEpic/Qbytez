import com.example.qbytezproduct.domain.model.ColorOption
import com.example.qbytezproduct.domain.model.ModelOption
import com.example.qbytezproduct.domain.model.ModifierGroup
import com.example.qbytezproduct.domain.model.ModifierItem
import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.domain.model.ProductVariants
import com.example.qbytezproduct.domain.model.StorageOption

object ProductDataSource {

    fun getProducts(): List<Product> = listOf(
        Product(
            id = "p001",
            name = "I Phone 16",
            price = 100.0,
            imageUrl = "https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-16-pro-finish-select-202409-6-3inch-deserttitanium?wid=400&hei=400&fmt=jpeg",
            barcode = "",
            unit = "1",
            stock = 9432,
            hasVariants = true,
            variants = ProductVariants(
                colors = listOf(
                    ColorOption(
                        id = "c1",
                        name = "Desert Titanium",
                        imageUrl = "https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-16-pro-finish-select-202409-6-3inch-deserttitanium?wid=200&hei=200&fmt=jpeg",
                        priceAdjustment = 40.0
                    ),
                    ColorOption(
                        id = "c2",
                        name = "Natural Titanium",
                        imageUrl = "https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-16-pro-finish-select-202409-6-3inch-naturaltitanium?wid=200&hei=200&fmt=jpeg",
                        priceAdjustment = 0.0
                    ),
                    ColorOption(
                        id = "c3",
                        name = "White Titanium",
                        imageUrl = "https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-16-pro-finish-select-202409-6-3inch-whitetitanium?wid=200&hei=200&fmt=jpeg",
                        priceAdjustment = 0.0
                    ),
                    ColorOption(
                        id = "c4",
                        name = "Black Titanium",
                        imageUrl = "https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-16-pro-finish-select-202409-6-3inch-blacktitanium?wid=200&hei=200&fmt=jpeg",
                        priceAdjustment = 0.0
                    )
                ),
                models = listOf(
                    ModelOption(
                        id = "m1",
                        name = "16 Pro",
                        displayInfo = "15.9cm Display",
                        priceAdjustment = 0.0
                    ),
                    ModelOption(
                        id = "m2",
                        name = "16 Pro Max",
                        displayInfo = "17.4cm Display",
                        priceAdjustment = 30.0
                    )
                ),
                storages = listOf(
                    StorageOption("s1", "128GB", 0.0),
                    StorageOption("s2", "256GB", 10.0),
                    StorageOption("s3", "512GB", 20.0),
                    StorageOption("s4", "1TB", 40.0)
                ),
                modifiers = listOf(
                    ModifierGroup(
                        id = "mg1",
                        name = "Modifiers",
                        items = listOf(
                            ModifierItem("mi1", "Mobile Cover", 20.0),
                            ModifierItem("mi2", "Screen Cover", 20.0),
                            ModifierItem("mi3", "Tempered Glass", 15.0),
                            ModifierItem("mi4", "Phone Stand", 10.0)
                        )
                    ),
                    ModifierGroup(
                        id = "mg2",
                        name = "Custom Modifiers",
                        items = listOf(
                            ModifierItem("mi5", "Charger", 50.0),
                            ModifierItem("mi6", "Back Case", 15.0),
                            ModifierItem("mi7", "Cable", 12.0),
                            ModifierItem("mi8", "Earphones", 25.0)
                        )
                    )
                )
            )
        ),
        Product(
            id = "p002",
            name = "Lay's Classic (Potato Chips)",
            price = 20.0,
//            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Lays_logo.svg/512px-Lays_logo.svg.png",
            imageUrl = "https://m.media-amazon.com/images/I/718mIkrmCfL._SX679_.jpg",
            barcode = "3 9238749 8947242",
            unit = "BOX",
            stock = 9432,
            hasVariants = false
        ),
        Product(
            id = "p003",
            name = "Lay's Classic (Potato Chips)",
            price = 20.0,
//            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Lays_logo.svg/512px-Lays_logo.svg.png",
            imageUrl = "https://m.media-amazon.com/images/I/71kow7ToNcL._SX679_.jpg",
            barcode = "3 9238749 8947242",
            unit = "BOX",
            stock = 9432,
            hasVariants = false
        ),
        Product(
            id = "p004",
            name = "Lay's American Style Cream & Onion (Potato Chips)",
            price = 20.0,
//            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Lays_logo.svg/512px-Lays_logo.svg.png",
            imageUrl = "https://ik.imagekit.io/wlfr/wellness/images/products/373070-1.jpg/tr:w-3840,c-at_max,cm-pad_resize,ar-1210-700,pr-true,f-auto,q-70,l-image,i-Wellness_logo_BDwqbQao9.png,lfo-bottom_right,w-200,h-90,c-at_least,cm-pad_resize,l-end",
            barcode = "3 9238749 8947242",
            unit = "BOX",
            stock = 9432,
            hasVariants = false
        ),
        Product(
            id = "p005",
            name = "Aashirvad Aata Quality Grains",
//            name = "Lay's American Style Cream & Onion (Potato Chips)",
            price = 20.0,
            imageUrl = "https://rukminim2.flixcart.com/image/850/1000/l1bz6kw0/flour/y/e/t/1-multigrain-atta-aashirvaad-original-imagcvzhjdzzmpyd.jpeg",
            barcode = "5 4321098 7654321",
            unit = "PKT",
            stock = 500,
            hasVariants = false
        )
    )
}
