package org.example.controller;

import org.example.controller.action.ActionDraw;
import org.example.controller.action.ActionMove;
import org.example.controller.action.AppAction;
import org.example.controller.state.UndoMachine;
import org.example.model.Model;
import org.example.model.factory.ShapeState;
import org.example.model.factory.ShapeType;
import org.example.view.MenuCreator;
import org.example.view.MyFrame;
import org.example.view.MyPanel;
import org.example.view.menu.CommandActionListener;
import org.example.view.menu.SwitchRedo;
import org.example.view.menu.SwitchUndo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// TODO: Сделать singleton класс
public class Controller {
    
    private static Controller instance;
    private final Model model;
    private final MyFrame frame;
    private final MyPanel panel;
    private AppAction action;
    private ShapeState shapeState;
    private final UndoMachine undoMachine = new UndoMachine();
    private Action undoAction;
    private Action redoAction;
    private Controller() {
        model = new Model();
        panel = new MyPanel(this);
        model.addObserver(panel);
        frame = new MyFrame();
        shapeState = new ShapeState(ShapeType.RECTANGULAR_SHAPE, true, Color.RED);
        action = new ActionDraw(model, shapeState);

        MenuCreator menuCreator = MenuCreator.getInstance();
        menuCreator.setController(this);
        menuCreator.setShapeState(shapeState);
        JMenuBar menuBar = menuCreator.createMenu();
        frame.setJMenuBar(menuBar);


        JToolBar jToolBar = menuCreator.createToolBar(JToolBar.VERTICAL);
        frame.add(jToolBar, BorderLayout.EAST);

        undoAction = new CommandActionListener("Отменить", new SwitchUndo(this));
        redoAction = new CommandActionListener("Повторить", new SwitchRedo(this));
        jToolBar.addSeparator();
        jToolBar.add(undoAction);
        jToolBar.add(redoAction);
        updateUndoRedo();

        frame.setPanel(panel);
        panel.revalidate();
        panel.repaint();
    }



    public static synchronized Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }
    public void mousePressed(Point point) {
       action.mousePressed(point);
    }
    public void mouseDragged(Point point) {
       action.mouseDragged(point);
    }

    public void draw(Graphics2D g2) {
        model.draw(g2);
    }
    public void switchActionDraw() {
        action = new ActionDraw(model, shapeState);
    }

    public void switchActionMove() {
        action = new ActionMove(model);
    }
    public void undo() {
        undoMachine.executeUndo();
        updateUndoRedo();
    }
    public void redo() {
        undoMachine.executeRedo();
        updateUndoRedo();
    }
    private void updateUndoRedo() {
        undoAction.setEnabled(undoMachine.isEnableRedo());
        redoAction.setEnabled(undoMachine.isEnableUndo());
    }
}
