create table RESOURCE (
	id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY key,
	name VARCHAR(50) NOT NULL,
	type VARCHAR(20) NOT NULL,
	state  VARCHAR(20) NOT NULL,
	description VARCHAR(100) NOT NULL,
	latitude DOUBLE PRECISION,
	longitude DOUBLE PRECISION,
	creation_date TIMESTAMPTZ NOT NULL,
	archived_date TIMESTAMPTZ
);


INSERT INTO resource (
    name,
    type,
    state,
    description,
    latitude,
    longitude,
    creation_date,
    archived_date
)
VALUES
-- AMBULANCES
(
    'Ambulance 01', 'AMBULANCE', 'AVAILABLE',
    'Advanced life support ambulance',
    36.7213, -4.4214, NOW(), NULL
),
(
    'Ambulance 02', 'AMBULANCE', 'AVAILABLE',
    'Basic life support ambulance',
    36.7150, -4.4250, NOW(), NULL
),
(
    'Ambulance 03', 'AMBULANCE', 'BUSY',
    'Advanced life support ambulance',
    36.7300, -4.4100, NOW(), NULL
),
(
    'Ambulance 04', 'AMBULANCE', 'AVAILABLE',
    'Basic life support ambulance',
    36.7400, -4.4500, NOW(), NULL
),
(
    'Ambulance 05', 'AMBULANCE', 'MAINTENANCE',
    'Advanced life support ambulance',
    36.7213, -4.4214, NOW(), NULL
),

-- POLICE
(
    'Police Unit 01', 'POLICE', 'AVAILABLE',
    'Police patrol unit',
    36.7190, -4.4200, NOW(), NULL
),
(
    'Police Unit 02', 'POLICE', 'AVAILABLE',
    'Police patrol unit',
    36.7250, -4.4300, NOW(), NULL
),
(
    'Police Unit 03', 'POLICE', 'BUSY',
    'Police patrol unit',
    36.7350, -4.4150, NOW(), NULL
),
(
    'Police Unit 04', 'POLICE', 'AVAILABLE',
    'Police patrol unit',
    36.7500, -4.4800, NOW(), NULL
),

-- FIRE
(
    'Fire Engine 01', 'FIRE', 'AVAILABLE',
    'Fire engine',
    36.7155, -4.4350, NOW(), NULL
),
(
    'Fire Engine 02', 'FIRE', 'AVAILABLE',
    'Fire engine',
    36.7300, -4.4400, NOW(), NULL
),
(
    'Fire Engine 03', 'FIRE', 'BUSY',
    'Fire engine',
    36.7400, -4.4200, NOW(), NULL
),
(
    'Fire Unit 04', 'FIRE', 'AVAILABLE',
    'Hazardous materials response unit',
    36.7600, -4.4700, NOW(), NULL
),

-- GUARDIA CIVIL
(
    'Guardia Civil Unit 01', 'GUARDIA_CIVIL', 'AVAILABLE',
    'Guardia Civil patrol unit',
    36.7180, -4.4250, NOW(), NULL
),
(
    'Guardia Civil Unit 02', 'GUARDIA_CIVIL', 'AVAILABLE',
    'Guardia Civil patrol unit',
    36.7450, -4.4600, NOW(), NULL
),
(
    'Guardia Civil Unit 03', 'GUARDIA_CIVIL', 'BUSY',
    'Guardia Civil patrol unit',
    36.7550, -4.4300, NOW(), NULL
),
(
    'Guardia Civil Unit 04', 'GUARDIA_CIVIL', 'AVAILABLE',
    'Guardia Civil patrol unit',
    36.6800, -4.4800, NOW(), NULL
),

-- CIVIL PROTECTION
(
    'Civil Protection Unit 01', 'CIVIL_PROTECTION', 'AVAILABLE',
    'Civil Protection response unit',
    36.7220, -4.4180, NOW(), NULL
),
(
    'Civil Protection Unit 02', 'CIVIL_PROTECTION', 'AVAILABLE',
    'Civil Protection response unit',
    36.7350, -4.4450, NOW(), NULL
),
(
    'Civil Protection Unit 03', 'CIVIL_PROTECTION', 'BUSY',
    'Civil Protection response unit',
    36.7500, -4.4550, NOW(), NULL
),
(
    'Civil Protection Unit 04', 'CIVIL_PROTECTION', 'AVAILABLE',
    'Civil Protection response unit',
    36.6900, -4.4600, NOW(), NULL
);