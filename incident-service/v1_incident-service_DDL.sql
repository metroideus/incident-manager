create table INCIDENT (
	id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY key,
	id_notifier VARCHAR(20) NOT NULL,
	description VARCHAR(1000) NOT NULL,
	code VARCHAR(15) NOT NULL,
	location VARCHAR(50),
	priority smallint NOT NULL,
	state VARCHAR(15) NOT NULL,
	creation_date TIMESTAMPTZ NOT NULL,
	archived_date TIMESTAMPTZ
);

CREATE TABLE TRAFFIC_INCIDENT (
    id BIGINT PRIMARY KEY,
    number_of_vehicles INTEGER,
    number_of_injured INTEGER,
    has_trapped_people BOOLEAN,
    has_fuel_leak BOOLEAN,
    requires_traffic_control BOOLEAN,
    CONSTRAINT fk_traffic_incident FOREIGN KEY (id)
        REFERENCES INCIDENT(id)
);

CREATE TABLE FIRE_INCIDENT (
    id BIGINT PRIMARY KEY,
    fire_type VARCHAR(50),
    has_trapped_people BOOLEAN,
    is_spreading BOOLEAN,
    building_type VARCHAR(50),

    CONSTRAINT fk_fire_incident
        FOREIGN KEY (id)
        REFERENCES incident(id)
);

CREATE TABLE MEDICAL_INCIDENT (
    id BIGINT PRIMARY KEY,
    number_of_patients INTEGER,
    medical_emergency_type VARCHAR(50),
    patient_is_conscious BOOLEAN,

    CONSTRAINT fk_medical_incident
        FOREIGN KEY (id)
        REFERENCES incident(id)
);

CREATE TABLE THEFT_INCIDENT (
    id BIGINT PRIMARY KEY,
    theft_type VARCHAR(50),
    number_of_suspects INTEGER,
    suspects_present BOOLEAN,
    violence_involved BOOLEAN,

    CONSTRAINT fk_theft_incident
        FOREIGN KEY (id)
        REFERENCES incident(id)
);

CREATE TABLE URBAN_INCIDENT (
    id BIGINT PRIMARY KEY,
    urban_issue_type VARCHAR(50),
    affects_traffic BOOLEAN,
    affects_pedestrians BOOLEAN,
    requires_road_closure BOOLEAN,
    affected_area_description VARCHAR(255),

    CONSTRAINT fk_urban_incident
        FOREIGN KEY (id)
        REFERENCES incident(id)
);

create table INCIDENT_TYPE (
	id smallint GENERATED ALWAYS AS IDENTITY PRIMARY key,
	code_name VARCHAR(15) NOT NULL,
	description VARCHAR(1000) NOT NULL
);

insert into incident_type (code_name, description) values 
('TRAFFIC', 'Traffic accident'),
('FIRE','Fire'),
('MEDICAL','Medical issue'),
('THEFT','Theft'),
('URBAN','Urban issue'),
('OTHER', 'Other issue');

create table STATE_TYPE (
	id smallint GENERATED ALWAYS AS IDENTITY PRIMARY key,
	code_name VARCHAR(15) NOT NULL,
	description VARCHAR(500) NOT NULL
);

insert into STATE_TYPE (code_name, description) values 
('REGISTERED', 'The incident has been registered'),
('ASIGNED','The incident has been asigned to a team'),
('MANAGING','The team is managing the incident'),
('CLOSED','The incident has been managed'),
('CANCELED','The incident has been canceled');