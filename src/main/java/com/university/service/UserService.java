package com.university.service;
import com.university.dao.UserDAO;
import com.university.model.User;
public class UserService {
    private UserDAO userDAO;
    
    public UserService() {
        this.userDAO = new UserDAO();
    }
    
    public User login(String username, String password) {
        User user = userDAO.getUserByUsername(username);
        if (user != null && user.isLocked()) {
            System.out.println("账户已被锁定，请联系管理员！");
            return null;
        }
        
        User loginUser = userDAO.login(username, password);
        if (loginUser == null) {
            user = userDAO.getUserByUsername(username);
            if (user != null) {
                int remainingAttempts = 3 - user.getLoginAttempts() - 1;
                if (remainingAttempts > 0) {
                    System.out.println("用户名或密码错误！还剩余 " + remainingAttempts + " 次尝试机会。");
                } else {
                    System.out.println("账户已被锁定！请联系管理员。");
                }
            } else {
                System.out.println("用户名或密码错误！");
            }
            return null;
        }
        
        return loginUser;
    }
    
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        if (!validatePasswordComplexity(newPassword)) {
            System.out.println("新密码不符合要求！密码长度必须≥6位。");
            return false;
        }
        
        boolean success = userDAO.changePassword(username, oldPassword, newPassword);
        if (success) {
            System.out.println("密码修改成功！");
        } else {
            System.out.println("原密码错误或修改失败！");
        }
        return success;
    }
    
    private boolean validatePasswordComplexity(String password) {
        return password != null && password.length() >= 6;
    }
    
    public User getUserByUsername(String username) {
        return userDAO.getUserByUsername(username);
    }
}