package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

public class Presentation2 {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(new File("config.txt"));
            
            // 1. Instanciation dynamique du DAO
            String daoClassName = scanner.next();
            Class cDao = Class.forName(daoClassName);
            IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();
            
            // 2. Instanciation dynamique du Métier
            String metierClassName = scanner.next();
            Class cMetier = Class.forName(metierClassName);
            IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();
            
            // 3. Injection de dépendance via réflexion
            Method method = cMetier.getMethod("setDao", IDao.class);
            method.invoke(metier, dao);
            
            // 4. Test
            System.out.println("Resultats = " + metier.calcul());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
