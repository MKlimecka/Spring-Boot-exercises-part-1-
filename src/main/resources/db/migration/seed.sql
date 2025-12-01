-- ==========================================================
-- USERS (10)
-- ==========================================================
INSERT INTO users (id, name, email, password) VALUES
                                                  (1, 'Anna Kowalska', 'anna.kowalska@example.com', 'AnnaHaslo1!'),
                                                  (2, 'Marek Nowak', 'marek.nowak@example.com', 'MarekPass2!'),
                                                  (3, 'Julia Wiśniewska', 'julia.wisniewska@example.com', 'Julia123!'),
                                                  (4, 'Tomasz Zieliński', 'tomasz.zielinski@example.com', 'TomZiel!'),
                                                  (5, 'Katarzyna Wójcik', 'k.wojcik@example.com', 'Kasienka89!'),
                                                  (6, 'Piotr Krawczyk', 'piotr.krawczyk@example.com', 'Krawczyk88!'),
                                                  (7, 'Magdalena Lewandowska', 'magda.lew@example.com', 'MagdaPass!'),
                                                  (8, 'Adam Kamiński', 'adam.kaminski@example.com', 'AdamQP!'),
                                                  (9, 'Ewa Szymańska', 'ewa.szymanska@example.com', 'EwaSecure!'),
                                                  (10, 'Paweł Dąbrowski', 'pawel.dabrowski@example.com', 'PawelDab11!');

-- ==========================================================
-- PROFILES (10)
-- ==========================================================
INSERT INTO profiles (id, bio, phone_number, date_of_birth, loyalty_points) VALUES
                                                                                (1, 'Książki', '501111111', '1991-03-12', 140),
                                                                                (2, 'Sport', '502222222', '1988-11-20', 80),
                                                                                (3, 'Podróże', '503333333', '1999-06-02', 25),
                                                                                (4, 'Majsterkowanie', '504444444', '1985-01-17', 200),
                                                                                (5, 'Makijaż', '505555555', '1993-09-05', 120),
                                                                                (6, 'Gry', '506666666', '1990-05-28', 300),
                                                                                (7, 'Rośliny', '507777777', '1994-02-12', 60),
                                                                                (8, 'Bieganie', '508888888', '1989-08-14', 180),
                                                                                (9, 'Dzieci', '509999999', '1992-04-30', 95),
                                                                                (10, 'Gadżety', '500000000', '1987-12-03', 260);

-- ==========================================================
-- ADDRESSES (10)
-- ==========================================================
INSERT INTO addresses (id, street, city, state, zip, user_id) VALUES
                                                                  (1, 'ul. Lipowa 12/4', 'Warszawa', 'Mazowieckie', '00-234', 1),
                                                                  (2, 'ul. Długa 8', 'Kraków', 'Małopolskie', '31-145', 2),
                                                                  (3, 'ul. Stefana Batorego 5', 'Gdańsk', 'Pomorskie', '80-309', 3),
                                                                  (4, 'ul. Słoneczna 22', 'Poznań', 'Wielkopolskie', '60-101', 4),
                                                                  (5, 'ul. Różana 14/2', 'Wrocław', 'Dolnośląskie', '50-423', 5),
                                                                  (6, 'ul. Leśna 56', 'Łódź', 'Łódzkie', '90-143', 6),
                                                                  (7, 'ul. Kościuszki 9', 'Szczecin', 'Zachodniopomorskie', '70-234', 7),
                                                                  (8, 'ul. Polna 3A', 'Katowice', 'Śląskie', '40-211', 8),
                                                                  (9, 'ul. Wiosenna 45', 'Lublin', 'Lubelskie', '20-541', 9),
                                                                  (10, 'ul. Jesionowa 18', 'Białystok', 'Podlaskie', '15-114', 10);

-- ==========================================================
-- CATEGORIES (5)
-- ==========================================================
INSERT INTO categories (id, name) VALUES
                                      (1, 'Elektronika'),
                                      (2, 'AGD'),
                                      (3, 'Dom i wnętrza'),
                                      (4, 'Sport'),
                                      (5, 'Moda');

-- ==========================================================
-- PRODUCTS (20)
-- ==========================================================
INSERT INTO products (id, name, price, description, category_id) VALUES
                                                                     (1, 'Smartfon Nova X10', 1899.00, 'Nowoczesny smartfon z ekranem OLED 6.5”, aparatem 48MP i 128GB pamięci.', 1),
                                                                     (2, 'Laptop AeroBook 15', 3499.00, 'Lekki laptop 15” z procesorem i5, 16GB RAM i dyskiem 512GB SSD.', 1),
                                                                     (3, 'Słuchawki WaveSound Pro', 299.00, 'Bluetooth 5.3, aktywna redukcja szumów, 30h pracy.', 1),
                                                                     (4, 'Ekspres AromaBar 500', 1299.00, 'Ciśnieniowy ekspres automatyczny z młynkiem i spieniaczem.', 2),
                                                                     (5, 'Odkurzacz AeroClean V9', 899.00, '40 minut pracy, filtr HEPA, lekka konstrukcja.', 2),
                                                                     (6, 'Blender NutriBlend 900', 249.00, 'Idealny do koktajli, smoothie i sosów.', 2),
                                                                     (7, 'Lampa SoftLight', 289.00, 'Minimalistyczna lampa LED do salonu lub sypialni.', 3),
                                                                     (8, 'Pościel Premium Cotton 160x200', 159.00, 'Bawełna 100%, miękka i przewiewna.', 3),
                                                                     (9, 'Organizer LoftGrid', 79.00, 'Metalowy organizer w stylu loft.', 3),
                                                                     (10, 'Buty RunFlex 3', 349.00, 'Lekkie buty z pianką amortyzującą.', 4),
                                                                     (11, 'Hantle StrongFit 2×5kg', 119.00, 'Idealne do ćwiczeń w domu.', 4),
                                                                     (12, 'Mata GymPro', 89.00, 'Antypoślizgowa, grubość 10mm.', 4),
                                                                     (13, 'Bluza UrbanFit', 159.00, 'Miękka, wygodna, regular fit.', 5),
                                                                     (14, 'Sukienka Summer Breeze', 199.00, 'Lekka, zwiewna, idealna na lato.', 5),
                                                                     (15, 'Kurtka ArcticShield', 349.00, 'Wodoodporna, ocieplana.', 5),
                                                                     (16, 'Sneakersy StreetWave', 229.00, 'Model unisex, nowoczesny design.', 5),
                                                                     (17, 'T-shirt Classic White', 39.00, 'Bawełna 100%, bestseller.', 5),
                                                                     (18, 'Perfumy Aurora 50ml', 119.00, 'Kwiatowo-owocowa kompozycja.', 5),
                                                                     (19, 'Krem Hydration Boost', 59.00, 'Nawilża i regeneruje.', 5),
                                                                     (20, 'Szampon SilkCare', 32.00, 'Keramidy, olejek arganowy.', 5);

-- ==========================================================
-- WISHLIST
-- ==========================================================
INSERT INTO wishlist (product_id, user_id) VALUES
                                               (1, 1),
                                               (4, 1),
                                               (10, 2),
                                               (5, 3),
                                               (13, 4),
                                               (7, 5),
                                               (16, 6),
                                               (12, 7),
                                               (3, 8),
                                               (20, 10);