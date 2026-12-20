-- lower(name), e não UNIQUE(name): precisa espelhar o findByNameIgnoreCase da aplicação.
CREATE UNIQUE INDEX ux_food_table_name_lower ON food_table (lower(name));
