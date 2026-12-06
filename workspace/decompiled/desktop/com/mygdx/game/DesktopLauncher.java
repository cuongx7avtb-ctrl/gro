/*
 * Decompiled with CFR 0.152.
 */
package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Graphics;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3WindowAdapter;
import com.badlogic.gdx.backends.lwjgl3.audio.Lwjgl3Audio;
import com.badlogic.gdx.graphics.Pixmap;
import com.mygdx.game.SafeOpenALAudio;
import gro.AppListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DesktopLauncher {
    private static final String[] ICON_FILES = new String[]{"logo128.png", "logo64.png", "logo48.png", "logo32.png", "logo16.png"};

    public static void main(String[] arg) {
        DesktopLauncher.installCrashLogger();
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("GoiRongClient");
        config.setWindowIcon(ICON_FILES);
        config.setWindowListener(new Lwjgl3WindowAdapter(){

            @Override
            public void focusLost() {
                AppListener.backgroundSince = System.currentTimeMillis();
                AppListener.inBackground = true;
            }

            @Override
            public void focusGained() {
                AppListener.inBackground = false;
                AppListener.backgroundSince = 0L;
            }

            @Override
            public void iconified(boolean isIconified) {
                if (isIconified) {
                    AppListener.inBackground = true;
                }
            }

            @Override
            public boolean closeRequested() {
                AppListener.logExit("Lwjgl3 closeRequested - cua so bi yeu cau dong (nguoi dung / he dieu hanh)", null);
                return true;
            }
        });
        Runtime.getRuntime().addShutdownHook(new Thread(() -> AppListener.logExit("JVM shutdown hook - tien trinh game ket thuc", null)));
        DesktopLauncher.scheduleTaskbarIconRefresh();
        try {
            new Lwjgl3Application(AppListener.gI(), config){

                @Override
                public Lwjgl3Audio createAudio(Lwjgl3ApplicationConfiguration config) {
                    try {
                        return new SafeOpenALAudio(16, 9, 512);
                    }
                    catch (Throwable t) {
                        System.err.println("[DesktopLauncher] khong tao duoc SafeOpenALAudio, dung mac dinh: " + t);
                        return super.createAudio(config);
                    }
                }
            };
        }
        catch (Throwable t) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), t);
            System.exit(1);
        }
    }

    private static void scheduleTaskbarIconRefresh() {
        Thread t = new Thread(() -> {
            long[] delays;
            for (long delay : delays = new long[]{3000L, 5000L, 12000L}) {
                try {
                    Thread.sleep(delay);
                }
                catch (InterruptedException e) {
                    return;
                }
                if (Gdx.app == null) continue;
                Gdx.app.postRunnable(DesktopLauncher::reapplyWindowIcon);
            }
        }, "taskbar-icon-refresh");
        t.setDaemon(true);
        t.start();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void reapplyWindowIcon() {
        Pixmap[] pixmaps = new Pixmap[ICON_FILES.length];
        try {
            for (int i = 0; i < ICON_FILES.length; ++i) {
                pixmaps[i] = new Pixmap(Gdx.files.internal(ICON_FILES[i]));
            }
            ((Lwjgl3Graphics)Gdx.graphics).getWindow().setIcon(pixmaps);
        }
        catch (Throwable e) {
            System.err.println("[DesktopLauncher] khong dat lai duoc icon cua so: " + e);
        }
        finally {
            for (Pixmap p : pixmaps) {
                if (p == null) continue;
                p.dispose();
            }
        }
    }

    private static void installCrashLogger() {
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            try {
                File logFile = new File("crash_java.log");
                try (PrintStream out = new PrintStream((OutputStream)new FileOutputStream(logFile, true), true, "UTF-8");){
                    out.println("==== " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + " | thread: " + thread.getName() + " ====");
                    throwable.printStackTrace(out);
                    out.println();
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            throwable.printStackTrace();
        });
    }
}

