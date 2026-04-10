package com.heritageloom.config;

import com.heritageloom.model.Product;
import com.heritageloom.model.User;
import com.heritageloom.repository.ProductRepository;
import com.heritageloom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the database with demo accounts and sample products on first run.
 * Matches the DEMO_ACCOUNTS from the React frontend exactly.
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        seedUsers();
        seedProducts();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return; // Already seeded

        List<User> users = List.of(
            User.builder().name("Priya Sharma")  .email("buyer@heritageloom.com")    .password("buyer123")    .role("Buyer").build(),
            User.builder().name("Raju Verma")    .email("artisan@heritageloom.com")  .password("artisan123")  .role("Artisan").build(),
            User.builder().name("Admin User")    .email("admin@heritageloom.com")    .password("admin123")    .role("Admin").build(),
            User.builder().name("Ananya Singh")  .email("marketer@heritageloom.com") .password("marketer123") .role("Marketing Specialist").build()
        );

        userRepository.saveAll(users);
        System.out.println("✅ Demo users seeded.");
    }

    private void seedProducts() {
        if (productRepository.count() > 0) return; // Already seeded

        List<Product> products = List.of(
            Product.builder()
                .name("Banarasi Silk Dupatta").artisan("Raju Verma").region("Varanasi, UP")
                .price(4200.0).usd(50.0).weave("Zari Brocade").material("Pure Silk")
                .color("Crimson & Gold").stock(8).rating(4.9).reviews(42).badge("Bestseller")
                .img("https://images.unsplash.com/photo-1617627143750-d86bc21e42bb?w=500&q=80")
                .certified(true)
                .story("Hand-woven over 72 hours using 400-year-old Banarasi techniques passed down through generations.")
                .build(),

            Product.builder()
                .name("Pochampally Ikat Saree").artisan("Lakshmi Devi").region("Telangana")
                .price(8500.0).usd(102.0).weave("Double Ikat").material("Cotton-Silk")
                .color("Indigo & Terracotta").stock(4).rating(4.8).reviews(27).badge("Rare Weave")
                .img("https://images.unsplash.com/photo-1610030469983-98e550d6193c?w=500&q=80")
                .certified(true)
                .story("Double ikat requires dyeing both warp and weft before weaving — only a handful of artisans master this.")
                .build(),

            Product.builder()
                .name("Kanjivaram Silk Saree").artisan("Murugan S.").region("Kanchipuram, TN")
                .price(18000.0).usd(216.0).weave("Korvai").material("Mulberry Silk")
                .color("Emerald & Ruby").stock(2).rating(5.0).reviews(61).badge("Heritage Craft")
                .img("https://images.unsplash.com/photo-1583391733956-6c78276477e2?w=500&q=80")
                .certified(true)
                .story("Each Kanjivaram takes 15-20 days to weave and uses gold zari threads that are 5% real gold.")
                .build(),

            Product.builder()
                .name("Jamdani Muslin Kurta").artisan("Rafiq Ahmed").region("Dhaka, Bangladesh")
                .price(5600.0).usd(67.0).weave("Jamdani Inlay").material("Fine Muslin")
                .color("White & Silver").stock(6).rating(4.7).reviews(19).badge("UNESCO Heritage")
                .img("https://images.unsplash.com/photo-1614676471928-2ed0ad1061a4?w=500&q=80")
                .certified(true)
                .story("Jamdani muslin is so fine it was historically called 'woven air' by Mughal emperors.")
                .build(),

            Product.builder()
                .name("Chanderi Silk Stole").artisan("Sunita Patel").region("Chanderi, MP")
                .price(3200.0).usd(38.0).weave("Chanderi Buti").material("Silk-Cotton")
                .color("Saffron & Ivory").stock(11).rating(4.6).reviews(34).badge("New Arrival")
                .img("https://images.unsplash.com/photo-1595777457583-95e059d581b8?w=500&q=80")
                .certified(false)
                .story("Chanderi fabrics blend silk and cotton to achieve a diaphanous drape unlike any other Indian textile.")
                .build(),

            Product.builder()
                .name("Pashmina Kashmiri Shawl").artisan("Farooq Khan").region("Kashmir Valley")
                .price(22000.0).usd(265.0).weave("Kani Brocade").material("Grade A Pashmina")
                .color("Ivory & Burgundy").stock(3).rating(4.9).reviews(88).badge("Luxury")
                .img("https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=500&q=80")
                .certified(true)
                .story("Authentic Grade A Pashmina sourced from Changthang plateau at 14,000ft elevation.")
                .build(),

            Product.builder()
                .name("Phulkari Dupatta").artisan("Gurpreet Kaur").region("Punjab")
                .price(2800.0).usd(34.0).weave("Phulkari Embroidery").material("Cotton")
                .color("Mustard & Magenta").stock(15).rating(4.5).reviews(23).badge("Handcrafted")
                .img("https://images.unsplash.com/photo-1606744888344-493238951221?w=500&q=80")
                .certified(false)
                .story("Phulkari means 'flower work' — every stitch is a vibrant expression of Punjabi folk art.")
                .build(),

            Product.builder()
                .name("Dhaka Muslin Saree").artisan("Hasina Begum").region("West Bengal")
                .price(12000.0).usd(144.0).weave("Fine Muslin").material("Cotton")
                .color("Pearl White & Gold").stock(5).rating(4.8).reviews(31).badge("Heritage")
                .img("https://images.unsplash.com/photo-1610030469983-98e550d6193c?w=500&q=80")
                .certified(true)
                .story("Revived after partition, this fine cotton weave continues a legacy dating back to Mughal courts.")
                .build()
        );

        productRepository.saveAll(products);
        System.out.println("✅ Sample products seeded.");
    }
}
