package org.example.view.menu;

import lombok.AllArgsConstructor;
import org.example.controller.Controller;

@AllArgsConstructor
public class SwitchRedo implements AppCommand {
    private Controller controller;
    @Override
    public void execute() {
        controller.redo();
    }
}
