CREATE TABLE public.order_statut(
	id_orderStatuts   SERIAL NOT NULL ,
	status            VARCHAR (50) NOT NULL ,
	date              TIMESTAMP  NOT NULL ,
	id_order          INT  NOT NULL  ,
	CONSTRAINT order_statut_PK PRIMARY KEY (id_orderStatuts)

	,CONSTRAINT order_statut_Order_FK FOREIGN KEY (id_order) REFERENCES public.Order(id_order)
)WITHOUT OIDS;