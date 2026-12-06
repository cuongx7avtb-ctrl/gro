/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.glutils.ShaderProgram
 */
package gro;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;

public final class vdtt_an {
    private static String a = "#ifdef GL_ES\nprecision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform mat4 u_projTrans;\n\nvoid main() {\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    if (color.r < 0.5 && color.g < 0.5&& color.b < 0.5){\n        color.rgb = vec3(0.3, 0.3, 0.3);\n    } else if (color.r > 0.5){\n        color.rgb = vec3(0.0, 0.0, 0.0);\n    }\n    gl_FragColor = color;\n}";
    private static String b = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform float hue;\n\n\nvec3 applyHue(vec3 rgb, float hue)\n{\n    float d = radians(hue);\n    vec3 k = vec3(0.57735);\n    float c = cos(hue);\n    return rgb * c + cross(k, rgb) * sin(d) + k * dot(k, rgb) * (1.0 - c);\n}\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    color.rgb = applyHue(color.rgb, hue);\n    gl_FragColor = color;\n}";
    private static String c = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform float hue;\n\n\nvec3 applyHue(vec3 rgb, float hue)\n{\n    float d = radians(hue);\n    vec3 k = vec3(0.57735);\n    float c = cos(hue);\n    return rgb * c + cross(k, rgb) * sin(d) + k * dot(k, rgb) * (1.0 - c);\n}\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    if (color.r > (80.0/255.0) && color.g > (80.0/255.0) && color.b < (80.0/255.0)){\n        color.rgb = applyHue(color.rgb, hue);\n    }\n    gl_FragColor = color;\n}";
    private static String d = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform float hue_value;\nuniform vec3 hue_color;\n\nvec3 applyHue(vec3 rgb, float hue)\n{\n    float d = radians(hue);\n    vec3 k = vec3(0.57735);\n    float c = cos(hue);\n    return rgb * c + cross(k, rgb) * sin(d) + k * dot(k, rgb) * (1.0 - c);\n}\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    color = vec4(vec3(0.299 * color.r + 0.587 * color.g + 0.114 * color.b), color.a);\n    vec4 colorized  = vec4(hue_color,color.a);\n    color = color*colorized;\n    color.rgb = applyHue(color.rgb, hue_value);\n    gl_FragColor = color;\n}";
    private static String e = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform float hue;\n\n\nvec3 applyHue(vec3 rgb, float hue)\n{\n    float d = radians(hue);\n    vec3 k = vec3(0.57735);\n    float c = cos(hue);\n    return rgb * c + cross(k, rgb) * sin(d) + k * dot(k, rgb) * (1.0 - c);\n}\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    color = vec4(vec3(0.299 * color.r + 0.587 * color.g + 0.114 * color.b), color.a);\n    color.rgb = vec3(1, color.g, color.b);\n    color.rgb = applyHue(color.rgb, hue);\n    gl_FragColor = color;\n}";
    private static String f = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform float brightness;\nuniform float contrast;\n\nvec3 applyContrast(vec3 color, float contrast)\n{\n    return color * contrast;\n}\n\nvec3 applyBrightness(vec3 color, float brightness)\n{\n    return color + vec3(brightness, brightness, brightness);\n}\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    vec3 vctr = applyContrast(color.rgb, contrast);\n    vec3 vbrt = applyBrightness(vctr, brightness);\n    gl_FragColor = vec4(vbrt, color.a);\n}";
    private static String p = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    float l = 0.299 * color.r + 0.587 * color.g + 0.114 * color.b;\n    float t = pow(clamp((l - 0.45) / 0.47, 0.0, 1.0), 1.9);\n    vec3 navy = vec3(0.02, 0.03, 0.14);\n    vec3 blue = vec3(0.10, 0.32, 0.90);\n    vec3 blackRed = vec3(0.05, 0.0, 0.01);\n    vec3 darkRed = vec3(0.34, 0.0, 0.02);\n    vec3 red = vec3(0.78, 0.03, 0.04);\n    vec3 bright = vec3(1.0, 0.30, 0.26);\n    vec3 rgb;\n    if (t < 0.03) {\n        rgb = mix(navy, blue, t / 0.03);\n    } else if (t < 0.12) {\n        rgb = mix(blackRed, darkRed, (t - 0.03) / 0.09);\n    } else if (t < 0.55) {\n        rgb = mix(darkRed, red, (t - 0.12) / 0.43);\n    } else {\n        rgb = mix(red, bright, (t - 0.55) / 0.45);\n    }\n    gl_FragColor = vec4(rgb, color.a);\n}";
    private static ShaderProgram pp = null;
    private static ShaderProgram g = null;
    private static ShaderProgram h = null;
    private static ShaderProgram i = null;
    private static ShaderProgram j = null;
    private static ShaderProgram k = null;
    private static ShaderProgram l = null;
    private static ShaderProgram m = null;
    private static ShaderProgram n = null;
    private static ShaderProgram o = null;

    public static void a() {
        try {
            if (g != null) {
                g.dispose();
            }
            g = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (h != null) {
                h.dispose();
            }
            h = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (i != null) {
                i.dispose();
            }
            i = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (j != null) {
                j.dispose();
            }
            j = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (k != null) {
                k.dispose();
            }
            k = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (l != null) {
                l.dispose();
            }
            l = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (m != null) {
                m.dispose();
            }
            m = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (n != null) {
                n.dispose();
            }
            n = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (o != null) {
                o.dispose();
            }
            o = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (pp != null) {
                pp.dispose();
            }
            pp = null;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static ShaderProgram p() {
        if (pp == null) {
            pp = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}", p);
        }
        return pp;
    }

    public static ShaderProgram b() {
        if (g == null) {
            g = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}", f);
        }
        return g;
    }

    public static ShaderProgram c() {
        if (h == null) {
            h = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}", a);
        }
        return h;
    }

    public static ShaderProgram d() {
        if (i == null) {
            i = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}", b);
        }
        return i;
    }

    public static ShaderProgram e() {
        if (m == null) {
            m = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\n\nuniform mat4 u_projTrans;\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main() {\n    v_color = a_color;\n    v_texCoords = a_texCoord0;\n    gl_Position = u_projTrans * a_position;\n}", "#ifdef GL_ES\nprecision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform mat4 u_projTrans;\n\nvoid main() {\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    color = vec4(vec3(0.299 * color.r + 0.587 * color.g + 0.114 * color.b), color.a);\n    gl_FragColor = color;\n}");
        }
        return m;
    }

    public static ShaderProgram f() {
        if (o == null) {
            boolean var0 = true;
            Color var1 = new Color(-1);
            o = new ShaderProgram("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projTrans;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nvarying float v_lightFix;\n\nvoid main()\n{\n   v_color = a_color;\n   v_texCoords = a_texCoord0;\n   v_color.a = pow(v_color.a * (255.0/254.0) + 0.5, 1.709);\n   v_lightFix = 1.0 + pow(v_color.a, 1.41421356);\n   gl_Position =  u_projTrans * a_position;\n}\n", "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\n\nvoid main(){\n    vec4 color = texture2D(u_texture, v_texCoords).rgba;\n    gl_FragColor = vec4(vec3(" + var1.r + ", " + var1.g + ", " + var1.b + "), color.a);\n\n}");
        }
        return o;
    }
}

