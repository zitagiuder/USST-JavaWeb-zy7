package com.example.spring_zy7.controller;

import com.example.spring_zy7.annotation.LoginRequired;
import com.example.spring_zy7.entity.User;
import com.example.spring_zy7.service.CaptchaService;
import com.example.spring_zy7.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private CaptchaService captchaService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        @RequestParam("captcha") String captcha,
                        HttpSession session,
                        Model model) {
        String sessionCaptcha = (String) session.getAttribute("captcha");
        if (sessionCaptcha == null || !sessionCaptcha.equals(captcha)) {
            model.addAttribute("error", "验证码错误");
            return "login";
        }
        session.removeAttribute("captcha");

        User user = userService.login(username, password);
        if (user == null) {
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }

        session.setAttribute("user", user);
        return "redirect:/messages";
    }

    @LoginRequired
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/captcha")
    public void captcha(HttpSession session, HttpServletResponse response) throws IOException {
        response.setContentType("image/jpeg");

        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        CaptchaService.CaptchaResult captchaResult = captchaService.generateCaptcha();
        session.setAttribute("captcha", captchaResult.getCode());
        ImageIO.write(captchaResult.getImage(), "jpeg", response.getOutputStream());
    }
}
