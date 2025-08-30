package com.leonwang.geminiplugin;

import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurationException;
import com.intellij.openapi.util.NlsContexts;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

public class GeminiConfigurable implements Configurable {
    
    private JTextField apiKeyField;
    private JPanel mainPanel;
    
    @Nls(capitalization = Nls.Capitalization.Title)
    @Override
    public String getDisplayName() {
        return "Gemini Cli [Beta]";
    }
    
    @Nullable
    @Override
    public JComponent createComponent() {
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        // API Key 标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        mainPanel.add(new JLabel("Gemini API Key:"), gbc);
        
        // API Key 输入框
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        apiKeyField = new JTextField(30);
        apiKeyField.setToolTipText("Enter your Gemini API Key from Google AI Studio");
        mainPanel.add(apiKeyField, gbc);
        
        // 说明文本
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel helpLabel = new JLabel("<html><small>" +
                "Get your API key from <a href='https://makersuite.google.com/app/apikey'>Google AI Studio</a><br/>" +
                "The API key will be used by the gemini CLI tool for authentication." +
                "</small></html>");
        helpLabel.setForeground(Color.GRAY);
        mainPanel.add(helpLabel, gbc);
        
        return mainPanel;
    }
    
    @Override
    public boolean isModified() {
        GeminiSettings settings = GeminiSettings.getInstance();
        String currentApiKey = apiKeyField != null ? apiKeyField.getText() : "";
        return !currentApiKey.equals(settings.getApiKey());
    }
    
    @Override
    public void apply() throws ConfigurationException {
        GeminiSettings settings = GeminiSettings.getInstance();
        if (apiKeyField != null) {
            settings.setApiKey(apiKeyField.getText().trim());
        }
    }
    
    @Override
    public void reset() {
        GeminiSettings settings = GeminiSettings.getInstance();
        if (apiKeyField != null) {
            apiKeyField.setText(settings.getApiKey());
        }
    }
    
    @Override
    public void disposeUIResources() {
        mainPanel = null;
        apiKeyField = null;
    }
}
