package com.example.spring_zy7.service;

import org.springframework.stereotype.Service;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

@Service
public class CaptchaService {
    public static class CaptchaResult {
        private final String code;
        private final BufferedImage image;

        public CaptchaResult(String code, BufferedImage image) {
            this.code = code;
            this.image = image;
        }

        public String getCode() {
            return code;
        }

        public BufferedImage getImage() {
            return image;
        }
    }

    public CaptchaResult generateCaptcha() {
        int width = 100;
        int height = 40;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(0, 0, width, height);

        g.setFont(new Font("Arial", Font.BOLD, 30));

        Random random = new Random();
        int num = random.nextInt(9000) + 1000;
        String captchaCode = String.valueOf(num);

        g.setColor(Color.BLUE);
        g.drawString(captchaCode, 15, 30);

        for (int i = 0; i < 10; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = random.nextInt(width);
            int y2 = random.nextInt(height);
            g.drawLine(x1, y1, x2, y2);
        }

        g.dispose();

        return new CaptchaResult(captchaCode, image);
    }
}
