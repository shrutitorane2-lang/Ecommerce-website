INSERT INTO products (name, category, price, image)
SELECT 'Classic T-Shirt', 'Fashion', 799.0, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Classic T-Shirt');

INSERT INTO products (name, category, price, image)
SELECT 'Running Shoes', 'Footwear', 2499.0, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Running Shoes');

INSERT INTO products (name, category, price, image)
SELECT 'Wireless Headphones', 'Electronics', 3499.0, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Wireless Headphones');
