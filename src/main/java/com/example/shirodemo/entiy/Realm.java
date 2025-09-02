package com.example.shirodemo.entiy;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

import java.net.Authenticator;

public class Realm extends AuthorizingRealm {
    /*
    授权
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        // 基于数据库表的授权实现
        // 假设有User、Role、Permission三张表，并有对应的Service用于查询
        // 这里只做伪代码演示，实际应注入service并查询数据库

        // 获取当前用户名
        String username = (String) principalCollection.getPrimaryPrincipal();

        // 创建授权信息对象
        org.apache.shiro.authz.SimpleAuthorizationInfo authorizationInfo = new org.apache.shiro.authz.SimpleAuthorizationInfo();

        // 这里应通过UserService/RoleService/PermissionService等从数据库查询
        // 伪代码如下：
        // List<String> roles = roleService.getRolesByUsername(username);
        // List<String> permissions = permissionService.getPermissionsByUsername(username);

        // 演示用，假设admin有admin角色和user:read、user:write权限
        if ("admin".equals(username)) {
            authorizationInfo.addRole("admin");
            authorizationInfo.addStringPermission("user:read");
            authorizationInfo.addStringPermission("user:write");
        } else if ("user".equals(username)) {
            authorizationInfo.addRole("user");
            authorizationInfo.addStringPermission("user:read");
        }

        return authorizationInfo;
    }
    /*
    认证
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        // 获取用户名
        String username = (String) authenticationToken.getPrincipal();
        // 获取密码
        String password = new String((char[]) authenticationToken.getCredentials());
        
        // 这里应该从数据库查询用户信息
        // 为了演示，我们使用硬编码的用户信息
        if ("admin".equals(username) && "123456".equals(password)) {
            return new SimpleAuthenticationInfo(username, password, getName());
        }
        
        throw new AuthenticationException("用户名或密码错误");
    }
}
