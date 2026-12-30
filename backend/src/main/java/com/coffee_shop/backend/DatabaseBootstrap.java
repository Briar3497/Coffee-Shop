package com.coffee_shop.backend;

import com.coffee_shop.backend.Entities.Category;
import com.coffee_shop.backend.Entities.Product;
import com.coffee_shop.backend.dao.CategoryRepository;
import com.coffee_shop.backend.dao.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseBootstrap{

    @Bean
    public CommandLineRunner loadCategories(CategoryRepository categoryRepository, ProductRepository productRepository) {
        return args -> {
            String[] categories = {
                    "Coffee",
                    "Tea",
                    "Baked Goods"
            };

            for (String categoryName : categories) {

                if (categoryRepository
                        .findByCategoryType(categoryName)
                        .isEmpty()) {

                    Category category = new Category();
                    category.setCategoryType(categoryName);

                    categoryRepository.save(category);
                }
            }

            if (productRepository.count() < 1) {
                Category category = categoryRepository
                        .findByCategoryType("Coffee")
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"));

                Product latte = new Product();
                latte.setProductName("Latte");
                latte.setProductPrice(5.99);
                latte.setProductImage("/images/latte.png");
                latte.setProductImageAlt("Latte coffee");
                latte.setProductDescription("Rich, smooth espresso blended with steamed milk and topped with a light layer of foam. A creamy, balanced classic—perfect for any time of day.");
                latte.setCategory(category);
                productRepository.save(latte);

                Product macchiato = new Product();
                macchiato.setProductName("Macchiato");
                macchiato.setProductPrice(5.99);
                macchiato.setProductImage("/images/Macchiato.png");
                macchiato.setProductImageAlt("Macchiato coffee");
                macchiato.setProductDescription("Bold espresso 'stained' with a dollop of velvety steamed milk or foam. A strong, concentrated coffee with just a touch of creaminess.");
                macchiato.setCategory(category);
                productRepository.save(macchiato);

                Product cappuccino = new Product();
                cappuccino.setProductName("Cappuccino");
                cappuccino.setProductPrice(5.99);
                cappuccino.setProductImage("/images/cappucino.png");
                cappuccino.setProductImageAlt("Cappuccino coffee");
                cappuccino.setProductDescription("A harmonious blend of rich espresso, perfectly steamed milk, and a velvety layer of frothy foam. The ideal balance of bold and creamy with a light, airy finish.");
                cappuccino.setCategory(category);
                productRepository.save(cappuccino);

                Product frappe = new Product();
                frappe.setProductName("Frappé");
                frappe.setProductPrice(6.99);
                frappe.setProductImage("/images/Frappe.png");
                frappe.setProductImageAlt("Frappé coffee");
                frappe.setProductDescription("A chilled, blended delight that combines rich coffee with ice and a touch of milk or cream for a smooth, frosty treat. Topped with whipped cream and a drizzle of syrup for the perfect summer pick-me-up.");
                frappe.setCategory(category);
                productRepository.save(frappe);

                Product espresso = new Product();
                espresso.setProductName("Espresso");
                espresso.setProductPrice(1.99);
                espresso.setProductImage("/images/espresso.png");
                espresso.setProductImageAlt("Espresso coffee");
                espresso.setProductDescription("A strong, concentrated shot of coffee made by forcing hot water through finely-ground beans. Rich, full-bodied, and intense—perfect for those who love their coffee bold and pure.");
                espresso.setCategory(category);
                productRepository.save(espresso);

                category = categoryRepository
                        .findByCategoryType("Tea")
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"));

                Product blackTea = new Product();
                blackTea.setProductName("Black Tea");
                blackTea.setProductPrice(4.99);
                blackTea.setProductImage("images/black_tea.png");
                blackTea.setProductImageAlt("Black Tea");
                blackTea.setProductDescription("A bold and full-bodied brew with a deep amber hue. Fully oxidized to release rich notes of malt and subtle cocoa, finished with a crisp, refreshing astringency. Best enjoyed plain or with a splash of milk.");
                blackTea.setCategory(category);
                productRepository.save(blackTea);

                Product greenTea = new Product();
                greenTea.setProductName("Green Tea");
                greenTea.setProductPrice(4.99);
                greenTea.setProductImage("images/green_tea.png");
                greenTea.setProductImageAlt("Green Tea");
                greenTea.setProductDescription("A delicate, unoxidized brew with a bright, golden-green hue. Known for its fresh, grassy aroma and clean, crisp finish, this tea offers a revitalizing experience any time of day.");
                greenTea.setCategory(category);
                productRepository.save(greenTea);

                Product oolongTea = new Product();
                oolongTea.setProductName("Oolong Tea");
                oolongTea.setProductPrice(4.99);
                oolongTea.setProductImage("images/oolong_tea.png");
                oolongTea.setProductImageAlt("Oolong Tea");
                oolongTea.setProductDescription("A vibrant, lightly oxidized brew with a silky mouthfeel. Delicately floral with a fragrance reminiscent of fresh orchids and sweet spring peas, finishing with a crisp, refreshing sweetness.");
                oolongTea.setCategory(category);
                productRepository.save(oolongTea);

                Product bobaTea = new Product();
                bobaTea.setProductName("Boba Tea");
                bobaTea.setProductPrice(5.99);
                bobaTea.setProductImage("images/Boba_tea.png");
                bobaTea.setProductImageAlt("Boba Tea");
                bobaTea.setProductDescription("An iconic, customizable experience featuring premium brewed tea shaken to a frothy perfection with your choice of creamy milk or refreshing fruit infusion.");
                bobaTea.setCategory(category);
                productRepository.save(bobaTea);

                category = categoryRepository
                        .findByCategoryType("Baked Goods")
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"));

                Product chocolateCroissant = new Product();
                chocolateCroissant.setProductName("Chocolate Croissants");
                chocolateCroissant.setProductPrice(5.99);
                chocolateCroissant.setProductImage("images/croissant.png");
                chocolateCroissant.setProductImageAlt("Chocolate Croissants");
                chocolateCroissant.setProductDescription("Hand-rolled pastry featuring high-quality European butter and premium bittersweet chocolate for a perfectly crisp exterior and luscious, melty interior.");
                chocolateCroissant.setCategory(category);
                productRepository.save(chocolateCroissant);

                Product muffins = new Product();
                muffins.setProductName("Muffins");
                muffins.setProductPrice(5.99);
                muffins.setProductImage("images/muffins.png");
                muffins.setProductImageAlt("Muffins");
                muffins.setProductDescription("Hearty yet light, our bakery-style muffins are crafted with premium ingredients and range from classic fruit-filled favorites to rich, indulgent chocolate.");
                muffins.setCategory(category);
                productRepository.save(muffins);

                Product scones = new Product();
                scones.setProductName("Scones");
                scones.setProductPrice(5.99);
                scones.setProductImage("images/scones.png");
                scones.setProductImageAlt("Scones");
                scones.setProductDescription("A traditional, lightly sweetened English pastry with a golden, crumbly exterior and a soft, pillowy heart. Best served warm with clotted cream and preserves.");
                scones.setCategory(category);
                productRepository.save(scones);

                Product cookies = new Product();
                cookies.setProductName("Cookies");
                cookies.setProductPrice(5.99);
                cookies.setProductImage("images/cookie.png");
                cookies.setProductImageAlt("Cookies");
                cookies.setProductDescription("A rotating assortment of handcrafted, small-batch cookies featuring a variety of textures, from golden-crisp edges to soft, melt-in-your-mouth centers.");
                cookies.setCategory(category);
                productRepository.save(cookies);

                Product brownies = new Product();
                brownies.setProductName("Brownies");
                brownies.setProductPrice(5.99);
                brownies.setProductImage("images/brownies.png");
                brownies.setProductImageAlt("Brownies");
                brownies.setProductDescription("Rich and decadent, our classic chocolate brownie features a dense, fudgy center and a signature crackly top crust.");
                brownies.setCategory(category);
                productRepository.save(brownies);
            }
        };
    }
}
