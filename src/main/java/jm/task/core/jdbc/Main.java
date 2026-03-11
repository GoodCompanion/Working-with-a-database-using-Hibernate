package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserDaoHibernateImpl userDaoHibernate = new UserDaoHibernateImpl();
        userDaoHibernate.createUsersTable();
        userDaoHibernate.saveUser("Vladimir", "Kalinin", (byte) 25);;
        userDaoHibernate.saveUser("Dmitriy", "Pavlenko", (byte) 20);
        userDaoHibernate.saveUser("Zaur", "Tregulov", (byte) 35);
        userDaoHibernate.saveUser("Maxim", "Mamedov", (byte) 14);
        userDaoHibernate.getAllUsers();
        userDaoHibernate.cleanUsersTable();
        userDaoHibernate.dropUsersTable();
    }
}
