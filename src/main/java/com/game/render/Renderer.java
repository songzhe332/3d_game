package com.game.render;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL30;

import java.nio.FloatBuffer;

public class Renderer {
    private int vaoId;
    private int vboId;
    public static final float[] TRIANGLE ={
            -0.5f,-0.5f,0.0f,
            0.5f,-0.5f,0.0f,
            0.0f,0.5f,0.0f
    };

    public int genVao(){
        return GL30.glGenVertexArrays();
    }

    public int genVbo(){
        return GL30.glGenBuffers();
    }

    public void bindVao(){
        vaoId = genVao();
        GL30.glBindVertexArray(vaoId);
    }

    public void bindVbo(){
        vboId = genVbo();
        GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER,vboId);
        FloatBuffer triangleBuffer = BufferUtils.createFloatBuffer(TRIANGLE.length);
        triangleBuffer.put(TRIANGLE).flip();
        GL30.glBufferData(GL30.GL_ARRAY_BUFFER,triangleBuffer,GL30.GL_STATIC_DRAW);
    }

    public void linkAttr(){
        GL30.glVertexAttribPointer(0,3,GL30.GL_FLOAT,false,3 * Float.BYTES,0);
        GL30.glEnableVertexAttribArray(0);
    }

    public void unbind(){
        GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER,0);
        GL30.glBindVertexArray(0);
    }

    public int getVaoId() {
        return vaoId;
    }
}
