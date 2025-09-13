DROP TABLE IF EXISTS doctors_data ;
  
CREATE TABLE doctors_data  (
  id INT AUTO_INCREMENT  PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  degree VARCHAR(50),
  experience VARCHAR(45),  
  speciality VARCHAR(100), 
  age INT,  
  availabletime VARCHAR(50),
  fee INT
);
