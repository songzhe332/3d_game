package com.game;

import com.game.render.Renderer;
import com.game.render.Shader;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import static org.lwjgl.system.MemoryUtil.NULL;

public class Game {
    private static final int WIDTH = 700;
    private static final int HEIGHT = 800;
    private static long window;
    private KeyHandler keyHandler;
    private Renderer renderer;
    private Shader vertexShader;
    private Shader fragmentShader;
    private int shaderProgram;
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
            GLFW.glfwDefaultWindowHints();
            initWindow();
            GLFW.glfwSetWindowCloseCallback(window,(window) -> cleanup());
            initGL();
            initRenderer();
            initShader();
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
        GL30.glClearColor(1f, 1f, 1f, 1f);
    }

    public void loop(){
        while(!GLFW.glfwWindowShouldClose(window)){
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
            GL30.glUseProgram(shaderProgram);
            GL30.glBindVertexArray(renderer.getVaoId());
            GL30.glDrawArrays(GL11.GL_TRIANGLES,0,3);
            GLFW.glfwSwapBuffers(window);
            keyHandler.handleEscape(window);
            GLFW.glfwPollEvents();
        }
    }

    public void cleanup(){
        GLFW.glfwDestroyWindow(window);
        GL.destroy();
    }

    public void initRenderer(){
        this.renderer = new Renderer();
        renderer.bindVao();
        renderer.bindVbo();
        renderer.linkAttr();
        renderer.unbind();
    }

    public void initShader(){
        this.vertexShader = new Shader("""
                #version 330 core
                layout (location = 0) in vec3 aPos;
                
                void main() {
                    gl_Position = vec4(aPos.x, aPos.y, aPos.z, 1.0);
                }
                """, GL30.GL_VERTEX_SHADER);
        this.fragmentShader = new Shader("""
                #version 330 core
                out vec4 FragColor;
                void main() {
                    FragColor = vec4(0.0f, 0.5f, 0.0f, 1.0f);
                }
                """, GL30.GL_FRAGMENT_SHADER);
        vertexShader.compile();
        fragmentShader.compile();
        Shader.createProgram();
        shaderProgram = Shader.getProgram();
        GL30.glAttachShader(shaderProgram,vertexShader.getShader());
        GL30.glAttachShader(shaderProgram,fragmentShader.getShader());
        GL30.glLinkProgram(shaderProgram);
        if(GL30.glGetProgrami(shaderProgram,GL30.GL_LINK_STATUS) == GL30.GL_FALSE){
            throw new IllegalStateException("着色器连接失败：" + GL30.glGetProgramInfoLog(shaderProgram));
        }
        GL30.glDeleteShader(vertexShader.getShader());
        GL30.glDeleteShader(fragmentShader.getShader());
    }
}
