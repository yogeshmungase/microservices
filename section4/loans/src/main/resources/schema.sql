CREATE TABLE IF NOT EXISTS `loans` (
`loan_id` int NOT NULL AUTO_INCREMENT,
`mobile_number` varchar(15) NOT NULL,
`loan_number` varchar(100) NOT NULL,
`loan_type` varchar(100) NOT NULL,
`total_loan` int NOT null,
`amount_paid` int NOT NULL,
`outstanding_amount` int NOT NULL,
`created_at` date not null,
`created_by` varchar(20) not null,
`updated_at` date DEFAULT null,
`updated_by` varchar(20) DEFAULT null,
PRIMARY KEY(`loan_id`)
);