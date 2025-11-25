package model.bo;

import model.bean.Users;
import model.dao.LoginDAO;

public class LoginBO {

    private LoginDAO loginDAO = new LoginDAO();

    public Users login(String username, String password) {
        return loginDAO.checkLogin(username, password);
    }
}
