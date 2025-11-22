DROP USER SCO CASCADE;

CREATE USER SCO IDENTIFIED BY Changeme0;
ALTER USER SCO QUOTA UNLIMITED ON DATA;
ALTER USER SCO QUOTA UNLIMITED ON USERS;

GRANT CREATE SESSION TO SCO WITH ADMIN OPTION;
GRANT CONNECT TO SCO;
ALTER SESSION SET CURRENT_SCHEMA = SCO;

DROP TABLE Item cascade constraints;
DROP TABLE Customer cascade constraints;
DROP TABLE Transactions cascade constraints;
DROP TABLE TransactionInfo cascade constraints;

CREATE TABLE Item (
                      itemID VARCHAR(5) PRIMARY KEY,
                      itemDesc VARCHAR(20),
                      unitPrice NUMBER(5,2))

CREATE TABLE CustomerInfo (
                              customerID VARCHAR(5) PRIMARY KEY,
                              customer VARCHAR(15),
                              address VARCHAR(15),
                              contactNumber VARCHAR(15))

CREATE TABLE Transactions (
                              transNumber VARCHAR(5)PRIMARY KEY,
                              customerID VARCHAR(5),
                              transDate DATE )

CREATE TABLE TransactionInfo (
                                 transNumber VARCHAR(5),
                                 itemID VARCHAR(5),
                                 quantity VARCHAR(5))

ALTER TABLE Transactions ADD CONSTRAINT fk_customer_ID FOREIGN KEY (customerID) REFERENCES CustomerInfo(customerID);
ALTER TABLE TransactionInfo  ADD CONSTRAINT fk_trans_Number FOREIGN KEY (transNumber) REFERENCES Transactions(transNumber);
ALTER TABLE TransactionInfo  ADD CONSTRAINT fk_item_ID FOREIGN KEY (itemID ) REFERENCES Item(itemID );

INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (01, 'Coocoo Cola', 50.00);
INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (02, 'Gardenya', 60.00);
INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (03, 'Stick U', 25.00);

INSERT INTO CustomerInfo (customerID, customer, address, contactNumber) VALUES (1, 'J. Dela Cruz', 'Tagaytay', 09191112223);
INSERT INTO CustomerInfo (customerID, customer, address, contactNumber) VALUES (2, 'A. Kenchum', 'Silang', 09991119219);
INSERT INTO CustomerInfo (customerID, customer, address, contactNumber) VALUES (3, 'G. Viscon', 'Alfonso', NULL);

INSERT INTO Transactions (transNumber, customerID, transDate) VALUES (1, 1, '04-11-2024');
INSERT INTO Transactions (transNumber, customerID, transDate) VALUES (2, 2, '04-11-2024');
INSERT INTO Transactions (transNumber, customerID, transDate) VALUES (3, 3, '04-12-2024');
INSERT INTO Transactions (transNumber, customerID, transDate) VALUES (4, 1, '04-12-2024');

INSERT INTO TransactionInfo (transNumber, itemID, quantity) VALUES (1, 1, 1);
INSERT INTO TransactionInfo (transNumber, itemID, quantity) VALUES (1, 2, 2);
INSERT INTO TransactionInfo (transNumber, itemID, quantity) VALUES (2, 1, 2);
INSERT INTO TransactionInfo (transNumber, itemID, quantity) VALUES (3, 2, 1);
INSERT INTO TransactionInfo (transNumber, itemID, quantity) VALUES (4, 3, 1);

commit;






