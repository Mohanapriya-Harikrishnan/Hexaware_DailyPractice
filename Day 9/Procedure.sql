CREATE DATABASE CollegeDB;

USE CollegeDB;

CREATE TABLE Student
(
    roll INT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    subject VARCHAR(30),
    marks INT,
    fee DECIMAL(10,2)
);
INSERT INTO Student VALUES
(101, 'Amit', 20, 'Python', 85, 15000),
(102, 'Neha', 21, 'Java', 75, 12000),
(103, 'Rahul', 19, 'SQL', 90, 10000),
(104, 'Priya', 22, 'Python', 65, 15000),
(105, 'Karan', 20, 'Java', 45, 12000),
(106, 'Simran', 23, 'SQL', 95, 10000);
select * from Student;
USE CollegeDB;

DELIMITER //

CREATE PROCEDURE CheckResult(IN p_roll INT)
BEGIN
    DECLARE v_marks INT;

    SELECT marks INTO v_marks
    FROM Student
    WHERE roll = p_roll;

    IF v_marks >= 40 THEN
        SELECT 'PASS' AS Result;
    ELSE
        SELECT 'FAIL' AS Result;
    END IF;
END //

DELIMITER ;
CALL CheckResult(101);
USE CollegeDB;

DELIMITER //

CREATE PROCEDURE FeeDiscount(IN p_roll INT)
BEGIN
    DECLARE v_fee DECIMAL(10,2);
    DECLARE v_discount DECIMAL(10,2);

    SELECT fee INTO v_fee
    FROM Student
    WHERE roll = p_roll;

    IF v_fee > 10000 THEN
        SET v_discount = v_fee * 0.10;
    ELSE
        SET v_discount = 0;
    END IF;

    SELECT v_fee AS OriginalFee,
           v_discount AS Discount,
           v_fee - v_discount AS FinalFee;
END //

DELIMITER ;

CALL FeeDiscount(101);


