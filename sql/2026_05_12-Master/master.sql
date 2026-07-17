CREATE TABLE user_accounts(
	user_id UUID NOT NULL,
	user_name VARCHAR(255),
	first_name VARCHAR(255),
	last_name VARCHAR(255),
	password_hash VARCHAR(255),
	phone_number varchar(255),
	email VARCHAR(255),
	age INTEGER,
	company VARCHAR(255),
	position VARCHAR(255),
	birth_date DATETIME,
	address_id UUID,
	avatar_id UUID,
	created_at DATETIME,
	updated_at DATETIME,
	PRIMARY KEY (user_id)
)

CREATE TABLE recipients(
	recipient_id UUID,
	user_id UUID,
	nick_name VARCHAR(255),
	first_name VARCHAR(255),
	last_name VARCHAR(255),
	phone_number VARCHAR(255),
	email VARCHAR(255),
	age INTEGER,
	company VARCHAR(255),
	position VARCHAR(255),
	about TEXT,
	address_id UUID,
	avatar_id UUID,
	birth_date DATETIME,
	created_at DATETIME,
	updated_at DATETIME,
	PRIMARY KEY (recipient_id)
)

CREATE TABLE social_link (
	link_id UUID,
	entity_type BIGINT NOT NULL,
	entity_id UUID NOT NULL,
	link_name VARCHAR(255),
	link_url VARCHAR(255) NOT NULL,
	link_type BIGINT,
	created_at DATETIME
)

CREATE TABLE avatar(
	avatar_id UUID,
	file_name VARCHAR(255),
	file_path VARCHAR(255),
	file_size INTEGER,
	file_type VARCHAR(255),
	created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
	created_by VARCHAR(255),
)

CREATE TABLE entity_tags (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	entity_type INTEGER NOT NULL,
	entity_id UUID NOT NULL,
	tag_id UUID NOT NULL,
	created_at DATETIME
)

CREATE TABLE tags(
	tag_id UUID PRIMARY KEY,
	tag_name VARCHAR(255),
	tag_color VARCHAR(255),
	created_at DATETIME
)

CREATE TABLE addresses (
	address_id UUID NOT NULL PRIMARY KEY,
	address_line_one TEXT,
	address_line_two TEXT,
	address_line_three TEXT,
	country_id INTEGER NOT NULL,
	state_id INTEGER NOT NULL,
	city_id INTEGER NOT NULL,
	postcode VARCHAR(12),
	created_at DATETIME,
	created_by VARCHAR(255),
	updated_at DATETIME,
	updated_by VARCHAR(255)
)

CREATE TABLE IF NOT EXISTS countries (
	country_id SERIAL,
	country_name VARCHAR(255),
	PRIMARY KEY (country_id)
)

CREATE TABLE states (
	state_id INTEGER NOT NULL INCREMENT,
	country_id INTEGER,
	state_code INTEGER,
	state_name VARCHAR(255),
	PRIMARY KEY (state_id)
)

CREATE TABLE cities (
	city_id INTEGER NOT NULL INCREMENT,
	state_id INTEGER,
	city_name VARCHAR(255),
	PRIMARY KEY (city_id)
)

CREATE TABLE audit_log (
	id INTEGER AUTO_INCREMENT PRIMARY KEY,
	user_id UUID NOT NULL,
	action_type INTEGER,
	description VARCHAR(255),
	created_at DATETIME DEFAULT CURRENT_TIMESTAMP
)