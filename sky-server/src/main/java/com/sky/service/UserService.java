package com.sky.service;

import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
/**
 * @author sky
 * @create 2023-04-07 11:37
 */
public interface UserService {
    /**
     * 微信登录
     * @param userLoginDTO
     * @return
     */
    User wxLogin(UserLoginDTO userLoginDTO);
}
