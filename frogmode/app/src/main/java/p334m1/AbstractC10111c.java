package p334m1;

import android.graphics.Rect;
import android.os.Build;
import android.text.TextPaint;
import p307j1.AbstractC8894f;
import p386s1.C10872b;

/* renamed from: m1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC10111c {

    /* renamed from: a */
    public static final ThreadLocal f43294a = new ThreadLocal();

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r6 >= r7) goto L24;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m16174a(TextPaint textPaint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC8894f.m14772h(textPaint, str);
        }
        int length = str.length();
        if (length != 1 || !Character.isWhitespace(str.charAt(0))) {
            float measureText = textPaint.measureText("\udfffd");
            float measureText2 = textPaint.measureText("m");
            float measureText3 = textPaint.measureText(str);
            float f8 = 0.0f;
            if (measureText3 != 0.0f) {
                if (str.codePointCount(0, str.length()) > 1) {
                    if (measureText3 <= measureText2 * 2.0f) {
                        int i8 = 0;
                        while (i8 < length) {
                            int charCount = Character.charCount(str.codePointAt(i8)) + i8;
                            f8 += textPaint.measureText(str, i8, charCount);
                            i8 = charCount;
                        }
                    }
                }
                if (measureText3 == measureText) {
                    ThreadLocal threadLocal = f43294a;
                    C10872b c10872b = (C10872b) threadLocal.get();
                    if (c10872b == null) {
                        c10872b = new C10872b(new Rect(), new Rect());
                        threadLocal.set(c10872b);
                    } else {
                        ((Rect) c10872b.f46268a).setEmpty();
                        ((Rect) c10872b.f46269b).setEmpty();
                    }
                    textPaint.getTextBounds("\udfffd", 0, 2, (Rect) c10872b.f46268a);
                    textPaint.getTextBounds(str, 0, length, (Rect) c10872b.f46269b);
                    return !r4.equals(r3);
                }
            }
            return false;
        }
        return true;
    }
}
