package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {
    GamePanel gp;
    KeyHandler keyH;

     public final int screenX;
     public final int screenY;

    int spriteCounter = 0;
    int spriteNum = 1;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth/2 -(gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);


        setDefaultValues();
        getPlayerImages();
    }

    public void setDefaultValues() {
        worldX= gp.tileSize * 19;
        worldY = gp.tileSize * 20;
        speed = 8;
        direction = "down";
    }

    public void getPlayerImages() {
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/Images/up1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/Images/up2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/Images/down1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/Images/down2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/Images/left1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/Images/left2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/Images/right1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/Images/right2.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    public void update() {
        boolean moved = false;

        if (keyH.upPressed) {
            direction = "up";
            worldY -= speed;
            moved = true;
        } else if (keyH.downPressed) {
            direction = "down";
            worldY += speed;
            moved = true;
        } else if (keyH.leftPressed) {
            direction = "left";
            worldX -= speed;
            moved = true;
        } else if (keyH.rightPressed) {
            direction = "right";
            worldX += speed;
            moved = true;
        }

        if (moved) {
            spriteCounter++;
            if (spriteCounter > 12) {
                spriteNum = (spriteNum == 1) ? 2 : 1;
                spriteCounter = 0;
            }
        }
    }

    public void draw(Graphics2D g2) {
        BufferedImage image = switch (direction) {
            case "up" -> (spriteNum == 1) ? up1 : up2;
            case "down" -> (spriteNum == 1) ? down1 : down2;
            case "left" -> (spriteNum == 1) ? left1 : left2;
            case "right" -> (spriteNum == 1) ? right1 : right2;
            default -> null;
        };

        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize ,null);
    }
}








