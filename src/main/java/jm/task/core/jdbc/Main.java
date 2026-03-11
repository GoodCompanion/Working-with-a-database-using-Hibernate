package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        UserDaoJDBCImpl userDaoJDBC = new UserDaoJDBCImpl();
//        userDaoJDBC.createUsersTable();
//        userDaoJDBC.saveUser("Vladimir", "Kalinin", (byte) 25);;
//        userDaoJDBC.saveUser("Dmitriy", "Pavlenko", (byte) 20);
//        userDaoJDBC.saveUser("Zaur", "Tregulov", (byte) 35);
//        userDaoJDBC.saveUser("Maxim", "Mamedov", (byte) 14);
//        userDaoJDBC.getAllUsers();
//        userDaoJDBC.cleanUsersTable();
//        userDaoJDBC.dropUsersTable();
        System.out.println("Попытка подключения к БД");
        UserDaoHibernateImpl userDaoHibernate = new UserDaoHibernateImpl();
        System.out.println("Подключение к БД прошло успешно");
        System.out.println("Попытка создать БД");
        userDaoHibernate.createUsersTable();
//        System.out.println("Попытка добавить пользователя");
//        userDaoHibernate.saveUser("Ivan", "Ivanov", (byte) 27);
//        userDaoHibernate.saveUser("Maxim", "Maximov", (byte) 19);
//        userDaoHibernate.saveUser("Vladimir", "Vladimirov", (byte) 24);
//        userDaoHibernate.saveUser("Denis", "Denisov", (byte) 37);
//        System.out.println("Попытка удалить БД");
//        userDaoHibernate.dropUsersTable();
//        System.out.println("Попытка удалить пользователя по id");
//        userDaoHibernate.removeUserById(1);
//        for (User user : userDaoHibernate.getAllUsers()) {
//            System.out.println(user);
//        }
        System.out.println("Попытка удалить всех пользователей");
        userDaoHibernate.cleanUsersTable();
    }
}
