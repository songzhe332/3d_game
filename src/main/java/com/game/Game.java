package com.game;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

import static org.lwjgl.system.MemoryUtil.NULL;

public class Game {
    private static final int WIDTH = 700;
    private static final int HEIGHT = 800;
    private static long window;
    private KeyHandler keyHandler;
    public static void main(){
        Game game = new Game();
        game.initGLFW();
    }

    public Game(){
        this.keyHandler = new KeyHandler();
    }

    public void initGLFW(){
        GLFWErrorCallback.createPrint(System.err).set();
        if(GLFW.glfwInit()){
            initWindow();
            GLFW.glfwSetWindowCloseCallback(window,(window) -> cleanup());
            initGL();
            loop();
        }
    }

    public void initWindow(){
        window = GLFW.glfwCreateWindow(WIDTH,HEIGHT,"Game",NULL,NULL);
        GLFW.glfwMakeContextCurrent(window);
        if(window == GLFW.GLFW_FALSE){
            throw new IllegalStateException("窗口初始化失败");
        }
    }

    public void initGL(){
        GL.createCapabilities();
        GLFW.glfwSwapInterval(1);
        //白色
        GL11.glClearColor(1,1,1,1);
    }

    public void loop(){
        while(!GLFW.glfwWindowShouldClose(window)){
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
            GLFW.glfwSwapBuffers(window);
            keyHandler.handleEscape(window);
            GLFW.glfwPollEvents();
        }
    }

    public void cleanup(){
        GLFW.glfwDestroyWindow(window);
        GL.destroy();
    }
}
