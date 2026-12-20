package com.tp.dao;

import java.util.logging.Logger;

public class DaoImpl implements IDao {

    private static final Logger logger = Logger.getLogger(DaoImpl.class.getName());


    public DaoImpl () {
    }


    @Override
    public double getValue() {
        logger.info("dao impl getValue");
        return 100;
    }
}
