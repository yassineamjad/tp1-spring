package com.tp.ext;

import com.tp.dao.DaoImpl;
import com.tp.dao.IDao;

import java.util.logging.Logger;

public class daoimpl2 implements IDao {

    private static final Logger logger = Logger.getLogger(daoimpl2.class.getName());

    @Override
    public double getValue() {

        logger.info("ext daoimpl2 getValue");
        return 200;
    }
}
