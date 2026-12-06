/*
 * Decompiled with CFR 0.152.
 */
package com.mygdx.game;

import com.badlogic.gdx.backends.lwjgl3.audio.OpenALLwjgl3Audio;
import com.mygdx.game.SafeMp3Music;

public class SafeOpenALAudio
extends OpenALLwjgl3Audio {
    private long lastLogTime;

    public SafeOpenALAudio(int simultaneousSources, int deviceBufferCount, int deviceBufferSize) {
        super(simultaneousSources, deviceBufferCount, deviceBufferSize);
        this.registerMusic("mp3", SafeMp3Music.class);
    }

    @Override
    public void update() {
        block2: {
            try {
                super.update();
            }
            catch (Throwable t) {
                long now = System.currentTimeMillis();
                if (now - this.lastLogTime <= 5000L) break block2;
                this.lastLogTime = now;
                System.err.println("[SafeOpenALAudio] loi update audio (bo qua): " + t);
                t.printStackTrace();
            }
        }
    }
}

