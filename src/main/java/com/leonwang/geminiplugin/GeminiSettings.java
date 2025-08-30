package com.leonwang.geminiplugin;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import com.intellij.util.xmlb.XmlSerializerUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@State(
    name = "GeminiPluginSettings",
    storages = @Storage("GeminiPlugin.xml")
)
public class GeminiSettings implements PersistentStateComponent<GeminiSettings> {
    
    public String apiKey = "";
    
    public static GeminiSettings getInstance() {
        return ApplicationManager.getApplication().getService(GeminiSettings.class);
    }
    
    @Nullable
    @Override
    public GeminiSettings getState() {
        return this;
    }
    
    @Override
    public void loadState(@NotNull GeminiSettings state) {
        XmlSerializerUtil.copyBean(state, this);
    }
    
    public String getApiKey() {
        return apiKey != null ? apiKey : "";
    }
    
    public void setApiKey(String key) {
        this.apiKey = key;
    }
}
