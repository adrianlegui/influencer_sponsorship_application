-- Initial test data
INSERT INTO brands (name, industry, budget) VALUES 
    ('Nike', 'Sports', 100000.00),
    ('Coca-Cola', 'Beverages', 150000.00),
    ('Tesla', 'Automotive', 200000.00);

INSERT INTO influencers (name, follower_count, engagement_rate) VALUES 
    ('Juan García', 500000, 8.50),
    ('María López', 1200000, 7.25),
    ('Carlos Martínez', 300000, 9.10),
    ('Ana Rodríguez', 750000, 8.75);

INSERT INTO offers (brand_id, influencer_id, amount, description, status) VALUES 
    (1, 1, 5000.00, 'Product endorsement campaign', 'PENDING'),
    (2, 2, 7500.00, 'Social media sponsorship', 'ACCEPTED'),
    (3, 3, 10000.00, 'Brand ambassador for 6 months', 'PENDING'),
    (1, 4, 6000.00, 'Instagram collaboration', 'REJECTED');
