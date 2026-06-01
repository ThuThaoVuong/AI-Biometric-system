-- =======================
-- ADMIN
-- =======================
IF NOT EXISTS (
    SELECT 1 FROM Admin WHERE email = 'admin@gmail.com'
)
BEGIN
    INSERT INTO Admin (fullName, email, password)
    VALUES (N'Admin', 'admin@gmail.com', '123456')
END;

-- =======================
-- STAFF NV001
-- =======================
IF NOT EXISTS (
    SELECT 1 FROM Staff WHERE staffCode = 'NV001'
)
BEGIN
    INSERT INTO Staff (staffCode, fullName, email, dob, status)
    VALUES ('NV001', N'Nguyen Van A', 'vana@gmail.com', '2000-01-01', 'ACTIVE')
END;

-- =======================
-- STAFF NV002
-- =======================
IF NOT EXISTS (
    SELECT 1 FROM Staff WHERE staffCode = 'NV002'
)
BEGIN
    INSERT INTO Staff (staffCode, fullName, email, dob, status)
    VALUES ('NV002', N'Tran Thi B', 'thib@gmail.com', '2001-02-02', 'ACTIVE')
END;

-- =======================
-- STAFF NV003
-- =======================
IF NOT EXISTS (
    SELECT 1 FROM Staff WHERE staffCode = 'NV003'
)
BEGIN
    INSERT INTO Staff (staffCode, fullName, email, dob, status)
    VALUES ('NV003', N'Le Van C', 'vanc@gmail.com', '1999-03-03', 'INACTIVE')
END;