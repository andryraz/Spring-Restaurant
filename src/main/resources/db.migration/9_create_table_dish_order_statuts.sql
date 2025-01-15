CREATE TABLE public.DishOrderStatut(
	id_DishOrderStatut   SERIAL NOT NULL ,
	orderStatut          VARCHAR (50) NOT NULL ,
	date                 TIMESTAMP  NOT NULL ,
	id_dishOrder         INT  NOT NULL  ,
	CONSTRAINT DishOrderStatut_PK PRIMARY KEY (id_DishOrderStatut)

	,CONSTRAINT DishOrderStatut_dish_order_FK FOREIGN KEY (id_dishOrder) REFERENCES public.dish_order(id_dishOrder)
)WITHOUT OIDS;