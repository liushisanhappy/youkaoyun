package com.jichi.club.gateway.auth;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * [Sa-Token 权限认证] 配置类
 * @author click33
 */
@Configuration
public class SaTokenConfigure {
    // 注册 Sa-Token全局过滤器
    @Bean
    public SaReactorFilter getSaReactorFilter() {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")    /* 拦截全部path */
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {
                    System.out.println("--------- flag 2，请求进入了拦截器，访问的 path 是：" + SaHolder.getRequest().getRequestPath());
                    // 登录校验 -- 拦截所有路由，并排除/user/doLogin 用于开放登录
                    // 正确写法：匹配 /auth/**，但排除 /auth/user/doLogin，对匹配的路径要求 admin 角色
                    SaRouter.match("/auth/**")
                            .notMatch("/auth/user/doLogin")  // 排除登录接口
                            .check(r -> StpUtil.checkRole("admin"));

// 其他规则同理，统一用链式调用
                    SaRouter.match("/oss/**")
                            .check(r -> StpUtil.checkLogin());  // 只需登录态

                    SaRouter.match("/subject/subject/add")
                            .check(r -> StpUtil.checkPermission("subject:add"));  // 需要特定权限

                    SaRouter.match("/subject/**")
                            .notMatch("/subject/subject/add")  // 已单独配置的接口可排除
                            .check(r -> StpUtil.checkLogin());  // 其他 subject 接口只需登录态
                    String satoken = SaHolder.getRequest().getHeader("satoken");
                    System.out.println("网关收到的 satoken：" + satoken);
                })
                // 异常处理方法：每次setAuth函数出现异常时进入
                ;
    }
}

