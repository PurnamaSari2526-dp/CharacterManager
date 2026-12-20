package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public class AppTheme {

    // WARNA UTAMA
    public static final Color BG_MAIN = Color.decode("#13131f");
    public static final Color BG_CARD = Color.decode("#24243a");
    public static final Color TEXT_MAIN = Color.decode("#dfe6e9");
    public static final Color TEXT_LIGHT = Color.WHITE;
    public static final Color GOLD = Color.decode("#fdcb6e");
    public static final Color BORDER_COLOR = Color.decode("#444466");

    // FONT
    public static final Font FONT_TITLE =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font FONT_SUBTITLE =
            new Font("SansSerif", Font.BOLD, 16);

    public static final Font FONT_BODY =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_LEVEL =
            new Font("SansSerif", Font.BOLD, 14);

    // KONSTANTA BATAS LEVEL EMAS
    public static final int LEVEL_GOLD_THRESHOLD = 5;

    // BORDER DEFAULT
    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_COLOR, 1),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)
            );

    // WARNA KARTU BERDASARKAN ROLE
    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return BG_CARD;
        }

        switch (type) {
            case WARRIOR:
                return new Color(120, 50, 50);

            case MAGE:
                return new Color(55, 65, 130);

            case ARCHER:
                return new Color(45, 110, 75);

            case HEALER:
                return new Color(100, 65, 110);

            default:
                return BG_CARD;
        }
    }

    // BORDER BERBEDA UNTUK SETIAP ROLE
    public static Border borderFor(CharacterType type) {

        Color borderColor;

        if (type == null) {
            borderColor = BORDER_COLOR;
        } else {
            switch (type) {
                case WARRIOR:
                    borderColor = new Color(220, 90, 90);
                    break;

                case MAGE:
                    borderColor = new Color(100, 130, 255);
                    break;

                case ARCHER:
                    borderColor = new Color(90, 200, 130);
                    break;

                case HEALER:
                    borderColor = new Color(190, 120, 220);
                    break;

                default:
                    borderColor = BORDER_COLOR;
                    break;
            }
        }

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 2),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        );
    }
}