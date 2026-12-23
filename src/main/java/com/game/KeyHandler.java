package com.game;

import org.lwjgl.glfw.GLFW;

public class KeyHandler {
    public void handleEscape(long window){
        if(GLFW.glfwGetKey(window,GLFW.GLFW_KEY_ESCAPE) != 0){
            GLFW.glfwSetWindowShouldClose(window,true);
        }
    }
}
