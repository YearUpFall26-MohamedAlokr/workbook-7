-- 1. Add a new supplier. 
-- INSERT INTO suppliers VALUE (5600,'USPS','US PS','US','US','ps','ps','08762','US','987281929','2199129812','isdfhisnf.com')
-- SELECT * FROM suppliers

-- 2. Add a new product provided by that supplier 
-- INSERT INTO products VALUE (5689,'PName',5600,1,50,5,100,100,1,0);
-- SELECT * FROM products;

-- 3. List all products and their suppliers. 
-- SELECT * FROM products 
-- Join suppliers ON products.SupplierID=suppliers.SupplierID; 

-- 4. Raise the price of your new product by 15%. 
-- UPDATE products SET UnitPrice=9999 WHERE ProductID=5689;
-- SELECT * FROM products 

-- 5. List the products and prices of all products from that supplier. 
 /*SELECT ProductName,UnitPrice FROM products 
 Join suppliers ON products.SupplierID=suppliers.SupplierID
 WHERE suppliers.SupplierID=5600; */

-- 6. Delete the new product. 
-- DELETE FROM products WHERE SupplierID=5600;

-- 7. Delete the new supplier. 
-- DELETE FROM suppliers WHERE SupplierID=5600;

-- 8. List all products.  
-- SELECT * FROM products;

-- 9. List all suppliers.
-- SELECT * FROM suppliers;