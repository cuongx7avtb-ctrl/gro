/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application$ApplicationType
 *  com.badlogic.gdx.Gdx
 */
package gro;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import gro.AppListener;
import gro.Binary;
import gro.DataCenter;
import gro.Message;
import gro.Reader;
import gro.Session;
import gro.Utlis;
import gro.Writer;
import gro.mConfig;
import gro.mSocket;
import java.io.DataInputStream;
import java.io.DataOutputStream;

final class RSendTypeClient
implements Runnable {
    final String a;
    final int b;
    final Session c;

    RSendTypeClient(Session var1, String var2, int var3) {
        this.c = var1;
        this.a = var2;
        this.b = var3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void run() {
        try {
            Reader var5;
            Writer var4;
            mSocket var2;
            Session var1 = this.c;
            var1.socket = var2 = new mSocket(this.a, this.b);
            var1 = this.c;
            mSocket var3 = this.c.socket;
            var1.writer = var4 = new Writer(new DataOutputStream(var3.socket.getOutputStream()));
            var1 = this.c;
            var3 = this.c.socket;
            this.c.socket.is = var3.socket.getInputStream();
            var1.reader = var5 = new Reader(new DataInputStream(var3.is));
            if (!this.c.isConnected) {
                this.c.close();
                return;
            }
            while (this.c.threadSendMessage == null || !this.c.threadSendMessage.isAlive() || this.c.threadRecvMessage == null || !this.c.threadRecvMessage.isAlive()) {
                Utlis.a(100L);
            }
            Utlis.a(100L);
            boolean var6 = false;
            this.c.isConnecting = false;
            Object object = this.c.lockTimeOut;
            synchronized (object) {
                this.c.lockTimeOut.notify();
            }
            AppListener.gI();
            System.out.println(Gdx.files.getLocalStoragePath());
            if (Gdx.files.isExternalStorageAvailable()) {
                if (Gdx.app.getType() != Application.ApplicationType.Desktop) {
                    Session.a(this.c, Gdx.files.getExternalStoragePath());
                } else {
                    String var7 = Binary.h("arr_binary");
                    if (var7 == null || var7.length() == 0) {
                        var7 = Utlis.d(15);
                        Binary.a("arr_binary", var7);
                    }
                    Session.a(this.c, Gdx.files.getExternalStoragePath() + Gdx.files.getLocalStoragePath() + var7);
                }
            } else {
                Session.a(this.c, Gdx.files.getLocalStoragePath());
            }
            var1 = this.c;
            DataCenter var11 = DataCenter.gI();
            Message var8 = new Message(-113);
            var8.writeByte(var11.m);
            var8.writeByte(var11.t);
            var8.writeShort(var11.n);
            var8.writeShort(var11.o);
            var8.writeByte(var11.p);
            var8.writeByte(mConfig.gI().b(2));
            var8.writeByte(var11.r);
            var1.send(var8);
            this.c.handler.a();
        }
        catch (Exception var10) {
            this.c.close();
            Thread.currentThread().interrupt();
        }
    }
}

