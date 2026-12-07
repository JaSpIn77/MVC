package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;
import org.example.model.factory.ShapeFactory;
import org.example.model.factory.ShapeState;

import java.awt.*;

public class ActionDraw implements AppAction {
    private Point firstPoint;
    private Model model;
    private ShapeFactory shapeFactory;
    private final ShapeState shapeState;
    private MyShape lastShape;

    public ActionDraw(Model model, ShapeState shapeState) {
        this.model = model;
        this.shapeState = shapeState;
        shapeFactory = ShapeFactory.getInstance();
    }


    private ActionDraw(Model model, ShapeState shapeState, MyShape lastShape) {
        this.model = model;
        this.shapeState = shapeState;
        this.lastShape = lastShape;
    }

    @Override
    public void mousePressed(Point point) {
        firstPoint = point;
        lastShape = null;
    }

    @Override
    public void mouseDragged(Point point) {

        if (lastShape == null) {
            lastShape = shapeFactory.createShape(shapeState);
            model.addShape(lastShape);
        }
        model.changeShape(firstPoint, point);
    }

    @Override
    public void execute() {
        model.addShape(lastShape);
    }

    @Override
    public void unexecute() {
        model.removeShape(lastShape);
    }

    @Override
    public AppAction cloneAction() {
        return lastShape == null ? null : new ActionDraw(model, shapeState, lastShape);
    }
}