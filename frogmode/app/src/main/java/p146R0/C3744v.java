package p146R0;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* renamed from: R0.v */
/* loaded from: classes3.dex */
public final class C3744v implements InterfaceC3745w {

    /* renamed from: a */
    public static boolean f13542a;

    /* renamed from: b */
    public static Constructor f13543b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p146R0.InterfaceC3745w
    /* renamed from: a */
    public StaticLayout mo6962a(C3746x c3746x) {
        char c6;
        char c8;
        Constructor constructor;
        StaticLayout staticLayout = null;
        if (f13542a) {
            constructor = f13543b;
            c6 = 11;
            c8 = '\n';
        } else {
            f13542a = true;
            c6 = 11;
            c8 = '\n';
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                f13543b = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            } catch (NoSuchMethodException unused) {
                f13543b = null;
                Log.e("StaticLayoutFactory", "unable to collect necessary constructor.");
            }
            constructor = f13543b;
        }
        if (constructor != null) {
            try {
                CharSequence charSequence = c3746x.f13544a;
                Integer valueOf = Integer.valueOf(c3746x.f13545b);
                TextPaint textPaint = c3746x.f13546c;
                Integer valueOf2 = Integer.valueOf(c3746x.f13547d);
                Layout.Alignment alignment = c3746x.f13549f;
                TextDirectionHeuristic textDirectionHeuristic = c3746x.f13548e;
                Float valueOf3 = Float.valueOf(1.0f);
                Float valueOf4 = Float.valueOf(0.0f);
                Boolean valueOf5 = Boolean.valueOf(c3746x.f13554k);
                TextUtils.TruncateAt truncateAt = c3746x.f13551h;
                Integer valueOf6 = Integer.valueOf(c3746x.f13552i);
                Integer valueOf7 = Integer.valueOf(c3746x.f13550g);
                Object[] objArr = new Object[13];
                objArr[0] = charSequence;
                objArr[1] = 0;
                objArr[2] = valueOf;
                objArr[3] = textPaint;
                objArr[4] = valueOf2;
                objArr[5] = alignment;
                objArr[6] = textDirectionHeuristic;
                objArr[7] = valueOf3;
                objArr[8] = valueOf4;
                objArr[9] = valueOf5;
                objArr[c8] = truncateAt;
                objArr[c6] = valueOf6;
                objArr[12] = valueOf7;
                staticLayout = (StaticLayout) constructor.newInstance(objArr);
            } catch (IllegalAccessException unused2) {
                f13543b = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            } catch (InstantiationException unused3) {
                f13543b = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            } catch (InvocationTargetException unused4) {
                f13543b = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            }
        }
        return staticLayout != null ? staticLayout : new StaticLayout(c3746x.f13544a, 0, c3746x.f13545b, c3746x.f13546c, c3746x.f13547d, c3746x.f13549f, 1.0f, 0.0f, c3746x.f13554k, c3746x.f13551h, c3746x.f13552i);
    }

    @Override // p146R0.InterfaceC3745w
    /* renamed from: b */
    public final boolean mo6963b(StaticLayout staticLayout) {
        return false;
    }
}
