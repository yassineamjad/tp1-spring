package com.tp.metier;

import com.tp.dao.IDao;

import java.util.logging.Logger;

public class MetierImpl implements IMetier {




    public MetierImpl() {
        this.dao = null;
    }

    private static final Logger logger = Logger.getLogger(MetierImpl.class.getName());
    private IDao dao;

    public MetierImpl(IDao dao) {
        this.dao = dao;
    }


    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        if (dao == null) {
            throw new IllegalStateException("Le DAO n'a pas été injecté.");
        }

        double valeurBase = dao.getValue();

        double resultat = valeurBase * 2;

        System.out.println("[METIER] Calcul effectué. Résultat : " + resultat);
        return resultat;
    }

    @Override
    public String toString() {
        return "MetierImpl{" +
                "dao=" + dao +
                '}';
    }
}
