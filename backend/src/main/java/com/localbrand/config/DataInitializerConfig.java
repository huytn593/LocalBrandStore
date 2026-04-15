package com.localbrand.config;

import com.localbrand.model.Category;
import com.localbrand.model.Order;
import com.localbrand.model.OrderItem;
import com.localbrand.model.OrderStatus;
import com.localbrand.model.Product;
import com.localbrand.model.Role;
import com.localbrand.model.User;
import com.localbrand.repository.CategoryRepository;
import com.localbrand.repository.OrderRepository;
import com.localbrand.repository.ProductRepository;
import com.localbrand.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
@SuppressWarnings("null")
public class DataInitializerConfig {

    @Value("${app.bootstrap-test-data:false}")
    private boolean bootstrapTestData;

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, 
                                    CategoryRepository categoryRepository,
                                    OrderRepository orderRepository,
                                    ProductRepository productRepository,
                                    PasswordEncoder passwordEncoder) {
        return args -> {
            User admin = ensureUser(userRepository, passwordEncoder, "admin@localbrand.com", "System Administrator", "admin123", Role.ADMIN);

            // --- Migration and Default Category ---
            String defaultCatName = "Bestsellers";
            Category defaultCat = categoryRepository.findByName(defaultCatName).orElseGet(() -> {
                Category cat = Category.builder()
                        .name(defaultCatName)
                        .description("Recommended products")
                        .createdAt(LocalDateTime.now())
                        .build();
                Category saved = categoryRepository.save(cat);
                System.out.println("Default Category 'Bestsellers' created.");
                return saved;
            });

            // Migrate products that don't have categoryName
            productRepository.findAll().forEach(product -> {
                if (product.getCategoryName() == null || product.getCategoryId() == null) {
                    product.setCategoryId(defaultCat.getId());
                    product.setCategoryName(defaultCat.getName());
                    productRepository.save(product);
                    System.out.println("Migrated product: " + product.getName());
                }
            });

            if (!bootstrapTestData) {
                return;
            }

            User demoUser = ensureUser(userRepository, passwordEncoder, "huytakoyaki@gmail.com", "Playwright Demo User", "123456", Role.USER);

            Product tee = ensureProduct(productRepository, defaultCat, "Playwright Tee", "Seeded product for local black-box tests", 199000, 25);
            Product hoodie = ensureProduct(productRepository, defaultCat, "Playwright Hoodie", "Extra seeded product for cart and admin flows", 349000, 18);

            if (orderRepository.findAll().isEmpty()) {
                Order seededOrder = Order.builder()
                        .userId(demoUser.getId())
                        .items(List.of(OrderItem.builder()
                                .productId(tee.getId())
                                .quantity(1)
                                .price(tee.getPrice())
                                .build()))
                        .totalPrice(tee.getPrice())
                        .status(OrderStatus.PENDING)
                        .shippingAddress("123 Duong ABC, Quan X, TP Y")
                        .paymentMethod("COD")
                        .paymentStatus("PENDING")
                        .createdAt(LocalDateTime.now())
                        .build();
                orderRepository.save(seededOrder);
                System.out.println("Seeded local test order.");
            }

            if (productRepository.count() < 2) {
                ensureProduct(productRepository, defaultCat, hoodie.getName(), hoodie.getDescription(), hoodie.getPrice(), hoodie.getStock());
            }
        };
    }

    private User ensureUser(UserRepository userRepository, PasswordEncoder passwordEncoder, String email, String name, String rawPassword, Role role) {
        User user = userRepository.findByEmail(email).orElseGet(User::new);
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        user.setVerified(true);
        user.setVerificationOtp(null);
        user.setOtpExpiry(null);
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        User savedUser = userRepository.save(user);
        System.out.println("Ensured user exists: " + email);
        return savedUser;
    }

    private Product ensureProduct(ProductRepository productRepository, Category category, String name, String description, double price, int stock) {
        Product product = productRepository.findAll().stream()
                .filter(existing -> name.equals(existing.getName()))
                .findFirst()
                .orElseGet(Product::new);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategoryId(category.getId());
        product.setCategoryName(category.getName());
        product.setImages(List.of());
        product.setRatingAverage(4.5);
        product.setRatingCount(12);
        if (product.getCreatedAt() == null) {
            product.setCreatedAt(LocalDateTime.now());
        }
        return productRepository.save(product);
    }
}
