package com.springbean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springbean.config.SpringConfig;
import com.springbean.pojo.User;


public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context= new AnnotationConfigApplicationContext(SpringConfig.class);
        
        UserService service=(UserService)context.getBean(UserService.class);    
       service.userInfo();
       
       
       User user1= (User) context.getBean(User.class);
       		user1.doMsg();
    }
}
