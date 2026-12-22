package com.sky.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserMapper;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class UserServiceImpl  implements UserService {
    //微信服务接口
    private static final String WX_LOGIN = "https://api.weixin.qq.com/sns/jscode2session";
    @Autowired
    private WeChatProperties weChatProperties;
    @Autowired
    private UserMapper userMapper;
    /**
     * 微信登录
     * @param userLoginDTO
     * @return
     */
    @Override
    public User wxLogin(UserLoginDTO userLoginDTO) {
        //获取openid
        String openid = getOpenId(userLoginDTO.getCode());
        //判断openid是否为空，为空表示登陆失败抛出业务异常
        if (!StringUtils.hasText(openid)) {
            //登录失败
            log.error("微信登录失败，openid为空");
            throw new LoginFailedException("微信登录失败");
        }
        //判断当前用户是否是新用户
        User user = userMapper.selectByOpenid(openid);
        if (user == null) {
            //新用户
            user = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            //如果是新用户则自动注册
            userMapper.insert(user);
        }
        //返回用户信息
        return user;
    }
    /**
     * 获取openid
     * @param code
     * @return
     */
    private String getOpenId(String code) {
        //调用微信接口服务，获得当前微信用户的openid
        Map<String, String> map = new HashMap<>();
        map.put("appid", weChatProperties.getAppid());
        map.put("secret", weChatProperties.getSecret());
        map.put("js_code", code);
        map.put("grant_type", "authorization_code");
        String json = HttpClientUtil.doGet(WX_LOGIN, map);

        JSONObject jsonObject = JSONObject.parseObject(json);
        if (jsonObject == null) {
            //接口调用失败（网络异常或返回非JSON），无法解析
            log.error("微信登录接口返回为空或非JSON：{}", json);
            return null;
        }
        String openid = jsonObject.getString("openid");
        if (!StringUtils.hasText(openid)) {
            //未获取到openid，打印微信返回的错误码便于排查
            log.error("微信登录失败，errcode：{}，errmsg：{}",
                    jsonObject.getInteger("errcode"), jsonObject.getString("errmsg"));
        }
        return openid;
    }
}
