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
import gro.ArrayServer;
import gro.Binary;
import gro.Caption;
import gro.DataCenter;
import gro.Server;
import java.util.Vector;

final class vdtt_e
implements Runnable {
    final AppListener a;

    vdtt_e(AppListener var1) {
        this.a = var1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public final void run() {
        block37: {
            block38: {
                int var5;
                boolean var24 = false;
                var24 = true;
                Vector<ArrayServer> var1 = new Vector<ArrayServer>();
                String var2 = DataCenter.aj && !AppListener.g() ? (Gdx.app.getType() == Application.ApplicationType.iOS ? Binary.a(DataCenter.gI().URL_SERVER_ASSET + "serverlistios.txt", 6) : Binary.a(DataCenter.gI().URL_SERVER_ASSET + "serverlistandroid.txt", 6)) : Binary.a(DataCenter.gI().URL_SERVER_ASSET + "serverlist.txt", 6);
                if (var2 == null || var2.isEmpty()) {
                    var2 = AppListener.q;
                }
                DataCenter.gI().server = null;
                String[] var3 = var2.replaceAll(" =", "=").replaceAll("= ", "=").split("id=");
                boolean var4 = true;
                for (var5 = 0; var5 < var3.length; ++var5) {
                    int var9;
                    if (var3[var5].trim().isEmpty()) continue;
                    String[] var6 = var3[var5].trim().split("\r\n");
                    ArrayServer var7 = new ArrayServer();
                    new ArrayServer().name = var6[0];
                    Vector<Server> var8 = new Vector<Server>();
                    for (var9 = 1; var9 < var6.length; ++var9) {
                        if (var6[var9].trim().isEmpty()) continue;
                        String[] var10 = var6[var9].split("=");
                        String[] var11 = var10[0].split(":");
                        String[] var12 = var10[1].split(":");
                        DataCenter.gI().ipServer = var12[1];
                        DataCenter.gI().portServer = Integer.parseInt(var12[2]);
                        Server var13 = new Server();
                        if (var11.length <= 1) {
                            var13.name = var10[0];
                        } else {
                            var13.text = var11[0];
                            var13.name = var11[1];
                        }
                        if (var13.text.toUpperCase().equals(Caption.pe)) continue;
                        var13.id = Short.parseShort(var12[0]);
                        var13.ipServer = var12[1];
                        var13.portServer = Short.parseShort(var12[2]);
                        var13.portCheckOnline = Short.parseShort(var12[3]);
                        if (var12.length > 4) {
                            var13.strSttaus = var12[4];
                        }
                        if (var12.length > 5) {
                            var13.isFocus = Boolean.parseBoolean(var12[5]);
                        }
                        if (var13.id == 101) {
                            var4 = false;
                            DataCenter.gI().ah = var13;
                            continue;
                        }
                        var4 = true;
                        var8.add(var13);
                    }
                    if (!var4) continue;
                    var7.server = new Server[var8.size()];
                    for (var9 = 0; var9 < var8.size(); ++var9) {
                        var7.server[var9] = (Server)var8.get(var9);
                        if (!var7.server[var9].isFocus) continue;
                        DataCenter.gI().server = var7.server[var9];
                    }
                    var1.add(var7);
                }
                DataCenter.gI().arrayServer = new ArrayServer[var1.size()];
                for (var5 = 0; var5 < var1.size(); ++var5) {
                    DataCenter.gI().arrayServer[var5] = (ArrayServer)var1.get(var5);
                }
                if (DataCenter.gI().server == null) {
                    ArrayServer var34 = DataCenter.gI().arrayServer[DataCenter.gI().arrayServer.length - 1];
                    DataCenter.gI().server = var34.server[var34.server.length - 1];
                    var24 = false;
                } else {
                    var24 = false;
                }
                if (!var24) break block37;
                try {
                    String[] var15 = Binary.h("arr_server").split(":");
                    for (int var16 = 0; var16 < DataCenter.gI().arrayServer.length; ++var16) {
                        for (int var17 = 0; var17 < DataCenter.gI().arrayServer[var16].server.length; ++var17) {
                            Server var18 = DataCenter.gI().arrayServer[var16].server[var17];
                            if (!var18.ipServer.toLowerCase().equals(var15[0].toLowerCase()) || var18.portServer != Integer.parseInt(var15[1])) continue;
                            DataCenter.gI().a(var18);
                            return;
                        }
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                DataCenter.gI().a(DataCenter.gI().server);
                break block37;
                catch (Exception var28) {
                    var24 = false;
                    if (!var24) break block38;
                    try {
                        String[] var15 = Binary.h("arr_server").split(":");
                        for (int var16 = 0; var16 < DataCenter.gI().arrayServer.length; ++var16) {
                            for (int var17 = 0; var17 < DataCenter.gI().arrayServer[var16].server.length; ++var17) {
                                Server var18 = DataCenter.gI().arrayServer[var16].server[var17];
                                if (!var18.ipServer.toLowerCase().equals(var15[0].toLowerCase()) || var18.portServer != Integer.parseInt(var15[1])) continue;
                                DataCenter.gI().a(var18);
                                return;
                            }
                        }
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    DataCenter.gI().a(DataCenter.gI().server);
                    catch (Throwable throwable) {
                        if (var24) {
                            try {
                                String[] var15 = Binary.h("arr_server").split(":");
                                for (int var16 = 0; var16 < DataCenter.gI().arrayServer.length; ++var16) {
                                    for (int var17 = 0; var17 < DataCenter.gI().arrayServer[var16].server.length; ++var17) {
                                        Server var18 = DataCenter.gI().arrayServer[var16].server[var17];
                                        if (!var18.ipServer.toLowerCase().equals(var15[0].toLowerCase()) || var18.portServer != Integer.parseInt(var15[1])) continue;
                                        DataCenter.gI().a(var18);
                                        return;
                                    }
                                }
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            DataCenter.gI().a(DataCenter.gI().server);
                        }
                        throw throwable;
                    }
                }
            }
            try {
                String[] var30 = Binary.h("arr_server").split(":");
                for (int var32 = 0; var32 < DataCenter.gI().arrayServer.length; ++var32) {
                    for (int var31 = 0; var31 < DataCenter.gI().arrayServer[var32].server.length; ++var31) {
                        Server var33 = DataCenter.gI().arrayServer[var32].server[var31];
                        if (!var33.ipServer.toLowerCase().equals(var30[0].toLowerCase()) || var33.portServer != Integer.parseInt(var30[1])) continue;
                        DataCenter.gI().a(var33);
                        return;
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            DataCenter.gI().a(DataCenter.gI().server);
            return;
        }
        try {
            String[] var30 = Binary.h("arr_server").split(":");
            for (int var32 = 0; var32 < DataCenter.gI().arrayServer.length; ++var32) {
                for (int var31 = 0; var31 < DataCenter.gI().arrayServer[var32].server.length; ++var31) {
                    Server var33 = DataCenter.gI().arrayServer[var32].server[var31];
                    if (!var33.ipServer.toLowerCase().equals(var30[0].toLowerCase()) || var33.portServer != Integer.parseInt(var30[1])) continue;
                    DataCenter.gI().a(var33);
                    return;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        DataCenter.gI().a(DataCenter.gI().server);
    }
}

