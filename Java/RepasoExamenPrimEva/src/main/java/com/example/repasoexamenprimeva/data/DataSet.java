package com.example.repasoexamenprimeva.data;

import com.example.repasoexamenprimeva.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Objects;
import java.util.Optional;

public class DataSet {


    private static ObservableList<User> listUser = FXCollections.observableArrayList();

    public static void initListUser(){
        listUser.add(new User("admin", "admin", "admin", "1234", 0));
        listUser.add(new User("user", "user", "user", "1234", 1));
    }

    //aniade usuario usando el correo
    public static boolean addUser(User user){
        Optional<User> userOptional = listUser.stream().filter(item -> item.getMail()
                .equalsIgnoreCase(user.getMail())).findAny();
        if (userOptional.isEmpty()){
            listUser.add(user);
            return true;
        }
        return false;
    }

    public static boolean removeUser(User user){
        return listUser.remove(user);
    }

    public static ObservableList<User> getListUser() {
        return listUser;
    }

    //devuelve {correo,perfil} si login es corecto
    public static Object[] getLogin(String mail, String pass){
        for (User user : listUser){
            if (user.getPass().equalsIgnoreCase(pass) && user.getMail().equalsIgnoreCase(mail)){
                return new Object[]{user.getMail(), user.getProfile()};
            }
        }

        return new Object[]{null, -1};
    }

    //devuelve user usando mail si existe user con el correo correspondiente
    public static User getUser(String mail){
        return listUser.stream().filter(item -> item.getMail().equalsIgnoreCase(mail)).findAny().get();
    }

    //devuelve cuantos usuarios hay con perfil 0
    public static int getAdmins(){
        return (int) listUser.stream().filter(i -> i.getProfile() == 0).count();
    }

}
