package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.*;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.border.Border;

public class CharacterFormPanel extends JPanel {

    private CharacterManager manager;
    private Runnable onAdded;

    private JTextField nameField;
    private JComboBox<CharacterType> roleBox;
    private JSpinner levelSpinner;
    private JLabel messageLabel;

    private Border originalNameBorder;
    private Border originalLevelBorder;

    private JFormattedTextField levelEditor;

    public CharacterFormPanel(CharacterManager manager, Runnable onAdded) {
        this.manager = manager;
        this.onAdded = onAdded;

        setLayout(new GridBagLayout());
        setBackground(AppTheme.BG_CARD);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.GOLD),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        createForm();
    }

    private void createForm() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("Tambah Karakter");
        title.setFont(AppTheme.FONT_SUBTITLE);
        title.setForeground(AppTheme.TEXT_LIGHT);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;

        JLabel nameLabel = createLabel("Nama Karakter");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(nameLabel, gbc);

        nameField = new JTextField(15);
        nameField.setFont(AppTheme.FONT_BODY);
        originalNameBorder = nameField.getBorder();

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(nameField, gbc);

        JLabel roleLabel = createLabel("Role Karakter");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(roleLabel, gbc);

        roleBox = new JComboBox<>(CharacterType.values());
        roleBox.setFont(AppTheme.FONT_BODY);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(roleBox, gbc);

        JLabel levelLabel = createLabel("Level (1-99)");
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(levelLabel, gbc);

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        levelSpinner.setFont(AppTheme.FONT_BODY);

        levelEditor = ((JSpinner.DefaultEditor)
                levelSpinner.getEditor()).getTextField();

        originalLevelBorder = levelEditor.getBorder();

        gbc.gridx = 0;
        gbc.gridy = 6;
        add(levelSpinner, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(AppTheme.TEXT_MAIN);
        messageLabel.setFont(AppTheme.FONT_BODY);

        gbc.gridx = 0;
        gbc.gridy = 7;
        add(messageLabel, gbc);

        JButton addButton = new JButton("Tambah Karakter");
        addButton.setFont(AppTheme.FONT_BODY);
        addButton.setBackground(AppTheme.GOLD);
        addButton.setForeground(Color.BLACK);
        addButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 8;
        add(addButton, gbc);

        addButton.addActionListener(e -> saveCharacter());
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_BODY);
        label.setForeground(AppTheme.TEXT_LIGHT);
        return label;
    }

    private String validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return "Nama karakter wajib diisi!";
        }

        String cleanName = name.trim();

        if (cleanName.length() < 3 || cleanName.length() > 20) {
            return "Nama harus terdiri dari 3 sampai 20 karakter!";
        }

        if (!cleanName.matches("[A-Za-z]+( [A-Za-z]+)*")) {
            return "Nama hanya boleh berisi huruf dan satu spasi antar kata!";
        }

        if (!java.lang.Character.isUpperCase(cleanName.charAt(0))) {
            return "Nama karakter harus diawali huruf kapital!";
        }

        if (manager.isNameTaken(cleanName)) {
            return "Nama karakter sudah digunakan!";
        }

        return null;
    }

    private void saveCharacter() {

        clearMessage();

        String name = nameField.getText().trim();

        String error = validateName(name);

        if (error != null) {
            showError(error, nameField);
            nameField.requestFocusInWindow();
            return;
        }

        try {
            levelSpinner.commitEdit();

            int level = (Integer) levelSpinner.getValue();

            CharacterType type =
                    (CharacterType) roleBox.getSelectedItem();

            Character character = new Character(name, type, level, 0);

            int previousTotal = manager.getTotalCharacters();

            manager.addCharacter(character);

            if (manager.getTotalCharacters() == previousTotal) {
                showError("Karakter gagal ditambahkan!", nameField);
                nameField.requestFocusInWindow();
                return;
            }

            showSuccess("Karakter berhasil ditambahkan!");

            nameField.setText("");
            roleBox.setSelectedIndex(0);
            levelSpinner.setValue(1);

            if (onAdded != null) {
                onAdded.run();
            }

            nameField.requestFocusInWindow();

        } catch (ParseException ex) {

            showError(
                    "Level harus berupa angka yang valid!",
                    levelEditor
            );

            levelEditor.requestFocusInWindow();

        } catch (IllegalArgumentException ex) {

            showError(ex.getMessage(), levelEditor);
            levelEditor.requestFocusInWindow();
        }
    }

    private void showError(String message, JComponent component) {

        messageLabel.setText(message);
        messageLabel.setForeground(Color.RED);

        component.setBorder(
                BorderFactory.createLineBorder(Color.RED, 2)
        );
    }

    private void showSuccess(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(new Color(85, 239, 196));
    }

    private void clearMessage() {

        messageLabel.setText(" ");

        nameField.setBorder(originalNameBorder);
        levelEditor.setBorder(originalLevelBorder);
    }
}