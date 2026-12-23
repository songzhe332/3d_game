package com.game.render;

import org.lwjgl.opengl.GL30;

public class Shader {
    private final String source;
    private final int shader;
    private static int program;
    public Shader(String source,int type){
        this.source = source;
        shader = GL30.glCreateShader(type);
    }
    public void compile(){
        GL30.glShaderSource(shader,source);
        GL30.glCompileShader(shader);
        if(GL30.glGetShaderi(shader,GL30.GL_COMPILE_STATUS) == GL30.GL_FALSE){
            throw new IllegalStateException("着色器编译失败：" + GL30.glGetShaderInfoLog(shader));
        }
    }

    public static void createProgram(){
        program = GL30.glCreateProgram();
    }

    public static int getProgram() {
        return program;
    }

    public int getShader() {
        return shader;
    }
}
