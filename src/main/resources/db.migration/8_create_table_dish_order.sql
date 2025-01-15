CREATE TABLE public.dish_order(
	id_dishOrder   SERIAL NOT NULL ,
	quantity       DOUBLE PRECISION  NOT NULL ,
	id_dish        INT  NOT NULL ,
	id_order       INT  NOT NULL  ,
	CONSTRAINT dish_order_PK PRIMARY KEY (id_dishOrder)

	,CONSTRAINT dish_order_dish_FK FOREIGN KEY (id_dish) REFERENCES public.dish(id_dish)
	,CONSTRAINT dish_order_Order0_FK FOREIGN KEY (id_order) REFERENCES public.Order(id_order)
)WITHOUT OIDS;