package com.tp.presentation;

import com.tp.dao.IDao;
import com.tp.metier.IMetier;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Presentation2 {
    public static void main(String[] args) throws Exception {
        Path config = Path.of(args.length == 0 ? "config.txt" : args[0]);
        System.out.println("Résultat = " + calculate(config));
    }

    public static double calculate(Path config) throws Exception {
        List<String> classes = Files.readAllLines(config).stream()
                .map(String::strip)
                .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                .toList();
        if (classes.size() != 2) {
            throw new IllegalArgumentException("Spécifiez une classe DAO puis une classe métier.");
        }
        IDao dao = Class.forName(classes.get(0)).asSubclass(IDao.class)
                .getDeclaredConstructor().newInstance();
        IMetier metier = Class.forName(classes.get(1)).asSubclass(IMetier.class)
                .getDeclaredConstructor().newInstance();
        metier.getClass().getMethod("setDao", IDao.class).invoke(metier, dao);
        return metier.calcul();
    }
}
