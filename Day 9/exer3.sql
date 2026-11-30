create database productdb;
use productdb;

create table products (
    product_id int primary key,
    product_name varchar(50),
    category varchar(30),
    quantity int,
    price decimal(10,2)
);
insert into products values
(101, 'Laptop', 'Electronics', 5, 50000),
(102, 'Mouse', 'Electronics', 15, 500),
(103, 'Keyboard', 'Electronics', 35, 1200),
(104, 'Chair', 'Furniture', 8, 3000),
(105, 'Table', 'Furniture', 25, 5000);

select * from products;
delimiter //

create procedure updatestock()
begin
    declare v_id int;
    declare v_name varchar(50);
    declare v_quantity int;
    declare v_newquantity int;
    declare finished int default 0;

    declare product_cursor cursor for
    select product_id, product_name, quantity
    from products;

    declare continue handler for not found
    set finished = 1;

    open product_cursor;

    read_loop: loop

        fetch product_cursor
        into v_id, v_name, v_quantity;

        if finished = 1 then
            leave read_loop;
        end if;

        if v_quantity < 10 then
            set v_newquantity = v_quantity + 20;

        elseif v_quantity between 10 and 30 then
            set v_newquantity = v_quantity + 10;

        else
            set v_newquantity = v_quantity;
        end if;

        update products
        set quantity = v_newquantity
        where product_id = v_id;

        select v_name as product_name,
               v_quantity as old_quantity,
               v_newquantity as updated_quantity;

    end loop;

    close product_cursor;

end //

delimiter ;
call updatestock();
select * from products;