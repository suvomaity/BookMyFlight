
-- City/Airport data for dropdowns (with real monument images from Wikimedia Commons)
INSERT INTO city (city_name, city_code, image_url)
SELECT 'Delhi', 'DEL', 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/India_Gate-Delhi_India11.JPG/800px-India_Gate-Delhi_India11.JPG'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='DEL');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Mumbai', 'BOM', 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/3a/Gateway_of_India%2C_Mumbai%2C_closeup.jpg/800px-Gateway_of_India%2C_Mumbai%2C_closeup.jpg'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='BOM');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Bangalore', 'BLR', 'https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/Vidhana_Soudha%2C_Bengaluru_%28January_2019%29.jpg/800px-Vidhana_Soudha%2C_Bengaluru_%28January_2019%29.jpg'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='BLR');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Kolkata', 'CCU', 'https://upload.wikimedia.org/wikipedia/commons/thumb/5/5c/Victoria_Memorial-Kolkata%2C_West_Bengal%2C_India.JPG/800px-Victoria_Memorial-Kolkata%2C_West_Bengal%2C_India.JPG'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='CCU');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Chennai', 'MAA', 'https://upload.wikimedia.org/wikipedia/commons/thumb/b/b5/Kapaleeshwarar_Temple%2C_Mylapore.jpg/800px-Kapaleeshwarar_Temple%2C_Mylapore.jpg'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='MAA');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Jaipur', 'JAI', 'https://upload.wikimedia.org/wikipedia/commons/thumb/f/f5/Hawa_Mahal_Palace.JPG/800px-Hawa_Mahal_Palace.JPG'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='JAI');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Goa', 'GOI', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/6e/Goa_beautiful_beach.JPG/800px-Goa_beautiful_beach.JPG'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='GOI');

INSERT INTO city (city_name, city_code, image_url)
SELECT 'Hyderabad', 'HYD', 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Charminar_sumeet_photography_3.JPG/800px-Charminar_sumeet_photography_3.JPG'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM city WHERE city_code='HYD');

-- 7 Indian flight deals only
INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Delhi', 'Mumbai', 2499, DATE_ADD(NOW(), INTERVAL 48 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Delhi' AND to_city='Mumbai');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Delhi', 'Goa', 3199, DATE_ADD(NOW(), INTERVAL 36 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Delhi' AND to_city='Goa');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Mumbai', 'Bangalore', 1899, DATE_ADD(NOW(), INTERVAL 24 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Mumbai' AND to_city='Bangalore');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Delhi', 'Jaipur', 1599, DATE_ADD(NOW(), INTERVAL 12 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Delhi' AND to_city='Jaipur');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Kolkata', 'Chennai', 2899, DATE_ADD(NOW(), INTERVAL 30 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Kolkata' AND to_city='Chennai');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Mumbai', 'Hyderabad', 1799, DATE_ADD(NOW(), INTERVAL 20 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Mumbai' AND to_city='Hyderabad');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Bangalore', 'Kolkata', 3499, DATE_ADD(NOW(), INTERVAL 40 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Bangalore' AND to_city='Kolkata');

-- Connecting route test data: Kolkata -> Mumbai and Mumbai -> Goa
-- (No direct Kolkata -> Goa deal exists, so searching it should show via Mumbai)
INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Kolkata', 'Mumbai', 2799, DATE_ADD(NOW(), INTERVAL 36 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Kolkata' AND to_city='Mumbai');

INSERT INTO deal (from_city, to_city, cost, expiry_time)
SELECT 'Mumbai', 'Goa', 1999, DATE_ADD(NOW(), INTERVAL 36 HOUR)
FROM dual WHERE NOT EXISTS (SELECT 1 FROM deal WHERE from_city='Mumbai' AND to_city='Goa');
