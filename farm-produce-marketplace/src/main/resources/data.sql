-- Sample data for products
-- Sample data for products
INSERT INTO products (id, name, description, price, stock, image_url) VALUES
    (1, 'Organic Apples', 'Crisp, sweet, and pesticide-free apples from local orchards.', 2.50, 120, 'https://www.orgpick.com/cdn/shop/articles/Apple_1024x1024.jpg?v=1547124407'),
    (2, 'Heirloom Tomatoes', 'Juicy and colorful tomatoes perfect for salads and sauces.', 3.20, 80, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTN9azBqPhcpjJ9jsaaTjfG6ctrBikyV8iEng&s'),
    (3, 'Free-range Eggs (12)', 'Fresh eggs from pasture-raised hens.', 4.80, 60, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRqtKqhKvfMdeEs5MEsJunRbpiEVT-rLBBaPQ&s'),
    (4, 'Baby Spinach', 'Tender spinach leaves, perfect for smoothies and salads.', 1.90, 150, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRATxx7sw9iiJ7bO-yfUSV5GpgzraJEOR1UgA&s'),
    (5, 'Carrots', 'Crunchy, sweet carrots ideal for roasting and snacks.', 1.40, 200, 'https://giy.ie/cdn/shop/articles/Carrots_Square.png?v=1742385197&width=5000'),
    (6, 'Strawberries', 'Fresh, juicy strawberries picked at peak ripeness.', 3.80, 90, 'https://athenslab.gr/images/blog/blog/TrophoScan/79-Strawberries-1024x683.jpg'),
    (7, 'Russet Potatoes', 'Hearty potatoes perfect for baking and mashing.', 2.10, 180, 'https://images.unsplash.com/photo-1518977676601-b53f82aba655?q=80&w=1200&auto=format&fit=crop'),
    (8, 'Broccoli', 'Tender florets rich in vitamins and fiber.', 2.30, 110, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS5HI921PGF_R6Kqm0ESAHt9BT9snCb1lghkQ&s'),
    (9, 'Raw Honey (500g)', 'Unfiltered wildflower honey from local beekeepers.', 6.50, 70, 'https://beeconservation.org.uk/cdn/shop/products/Honey-in-jar-with-honey-dipper-honeycomb-and-lavender-flowers-on-the-side.jpg?v=1520255279'),
    (10, 'Goat Cheese', 'Creamy goat cheese with a mild tang.', 5.40, 40, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQdb95cmh0xeLQW9kJ0JqTOOdZV5IwVpsmVqA&s'),
    (11, 'Blueberries', 'Antioxidant-rich blueberries, great for smoothies.', 3.10, 130, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTSvaN01dvjOSPps11ZfwYARbNLNuC3dQdwxw&s'),
    (12, 'Cucumbers', 'Cool, crisp cucumbers perfect for salads.', 1.20, 160, 'https://www.farmersstop.com/cdn/shop/files/33958193594451_540x540.webp?v=1748677358')
ON CONFLICT (id) DO UPDATE SET
    name = EXCLUDED.name,
    description = EXCLUDED.description,
    price = EXCLUDED.price,
    stock = EXCLUDED.stock,
    image_url = EXCLUDED.image_url;



