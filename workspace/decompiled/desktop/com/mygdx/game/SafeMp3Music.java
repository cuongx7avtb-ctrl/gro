/*
 * Decompiled with CFR 0.152.
 */
package com.mygdx.game;

import com.badlogic.gdx.backends.lwjgl3.audio.Mp3;
import com.badlogic.gdx.backends.lwjgl3.audio.OpenALLwjgl3Audio;
import com.badlogic.gdx.files.FileHandle;

public class SafeMp3Music
extends Mp3.Music {
    private boolean failed;

    public SafeMp3Music(OpenALLwjgl3Audio audio, FileHandle file) {
        super(audio, file);
    }

    @Override
    public int read(byte[] buffer) {
        try {
            return super.read(buffer);
        }
        catch (Throwable t) {
            if (!this.failed) {
                this.failed = true;
                System.err.println("[SafeMp3Music] loi doc mp3, bo qua phan con lai: " + t);
            }
            return 0;
        }
    }

    @Override
    public void reset() {
        try {
            super.reset();
            this.failed = false;
        }
        catch (Throwable t) {
            System.err.println("[SafeMp3Music] loi reset mp3: " + t);
        }
    }
}

