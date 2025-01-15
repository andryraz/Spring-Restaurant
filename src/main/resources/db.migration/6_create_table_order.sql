CREATE TABLE public.Order(
	id_order    SERIAL NOT NULL ,
	reference   VARCHAR (50) NOT NULL ,
	date        TIMESTAMP  NOT NULL  ,
	CONSTRAINT Order_PK PRIMARY KEY (id_order)
)WITHOUT OIDS;