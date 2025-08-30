package com.leonwang.geminiplugin;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.plugins.terminal.ShellTerminalWidget;
import org.jetbrains.plugins.terminal.TerminalView;
import org.jetbrains.annotations.NotNull;

public class GeminiConsoleAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getData(CommonDataKeys.PROJECT);
        
        if (project == null) {
            Messages.showErrorDialog("No project is currently open.", "Gemini Cli [Beta]");
            return;
        }

        // 打开 Terminal 并执行 gemini 命令
        openTerminalWithGemini(project);
    }

    private void openTerminalWithGemini(Project project) {
        ToolWindowManager toolWindowManager = ToolWindowManager.getInstance(project);
        ToolWindow terminalToolWindow = toolWindowManager.getToolWindow("Terminal");
        
        if (terminalToolWindow == null) {
            Messages.showErrorDialog("Terminal tool window not found.", "Gemini Cli [Beta]");
            return;
        }
        
        // 激活并显示 Terminal 工具窗口
        terminalToolWindow.activate(() -> {
            // 获取 Terminal 视图
            TerminalView terminalView = TerminalView.getInstance(project);
            if (terminalView != null) {
                // 创建新的 terminal 会话
                try {
                    ShellTerminalWidget widget = terminalView.createLocalShellWidget(project.getBasePath(), "Gemini Cli");
                    if (widget != null) {
                        // 设置 API Key 环境变量（如果配置了的话）
                        GeminiSettings settings = GeminiSettings.getInstance();
                        String apiKey = settings.getApiKey();
                        
                        // 等待 terminal 初始化完成
                        com.intellij.util.ui.UIUtil.invokeLaterIfNeeded(() -> {
                            try {
                                Thread.sleep(1000); // 等待 terminal 完全初始化
                                
                                // 如果有 API Key，先设置环境变量
                                if (!apiKey.isEmpty()) {
                                    widget.executeCommand("export GEMINI_API_KEY=\"" + apiKey + "\"");
                                    Thread.sleep(200);
                                }
                                
                                // 执行 gemini 命令
                                widget.executeCommand("gemini");
                            } catch (InterruptedException ex) {
                                Thread.currentThread().interrupt();
                            } catch (java.io.IOException ex) {
                                Messages.showErrorDialog(
                                    "Failed to execute gemini command: " + ex.getMessage(),
                                    "Gemini Cli [Beta]"
                                );
                            }
                        });
                    }
                } catch (Exception ex) {
                    Messages.showErrorDialog(
                        "Failed to create terminal session: " + ex.getMessage(),
                        "Gemini Cli [Beta]"
                    );
                }
            }
        });
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        // 只在有项目打开时启用此动作
        Project project = e.getData(CommonDataKeys.PROJECT);
        e.getPresentation().setEnabled(project != null);
    }
}
