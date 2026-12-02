package p334m1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import java.util.List;
import p064H2.C1426f;
import p189W0.C5179E;
import p213Y6.AbstractC5779a;
import p247c4.AbstractC6513v;
import p271f3.AbstractC7166j;
import p317k2.C8991t;
import p325l1.C9557e;
import p325l1.C9559g;
import p325l1.InterfaceC9556d;
import p333m0.AbstractC10102f;
import p369q1.AbstractC10683h;
import p369q1.C10679d;
import p384s.C10835o;

/* renamed from: m1.e */
/* loaded from: classes.dex */
public abstract class AbstractC10113e {

    /* renamed from: a */
    public static final AbstractC10102f f43297a;

    /* renamed from: b */
    public static final C10835o f43298b;

    static {
        Trace.beginSection(AbstractC5779a.m9581Y("TypefaceCompat static init"));
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            f43297a = new C10118j();
        } else if (i8 >= 28) {
            f43297a = new C10117i();
        } else if (i8 >= 26) {
            f43297a = new C10116h();
        } else if (i8 < 24 || !C10115g.m16183I0()) {
            f43297a = new C10114f();
        } else {
            f43297a = new C10115g();
        }
        f43298b = new C10835o(16);
        Trace.endSection();
    }

    /* renamed from: a */
    public static Typeface m16177a(Context context, InterfaceC9556d interfaceC9556d, Resources resources, int i8, String str, int i9, int i10, C1426f c1426f, boolean z8) {
        Typeface mo16080Q;
        if (interfaceC9556d instanceof C9559g) {
            C9559g c9559g = (C9559g) interfaceC9556d;
            String m15857d = c9559g.m15857d();
            Typeface typeface = null;
            if (m15857d != null && !m15857d.isEmpty()) {
                Typeface create = Typeface.create(m15857d, 0);
                Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
                if (create != null && !create.equals(create2)) {
                    typeface = create;
                }
            }
            if (typeface != null) {
                if (c1426f != null) {
                    c1426f.m3112d(typeface);
                }
                return typeface;
            }
            boolean z9 = !z8 ? c1426f != null : c9559g.m15855b() != 0;
            int m15858e = z8 ? c9559g.m15858e() : -1;
            Handler m3108h = C1426f.m3108h();
            C5179E c5179e = new C5179E(22, c1426f);
            List m12522p = c9559g.m15854a() != null ? AbstractC7166j.m12522p(c9559g.m15856c(), c9559g.m15854a()) : AbstractC7166j.m12521o(c9559g.m15856c());
            C8991t c8991t = new C8991t(c5179e, 4, AbstractC6513v.m11431z(m3108h));
            if (!z9) {
                mo16080Q = AbstractC10683h.m17174c(context, m12522p, i10, c8991t);
            } else {
                if (m12522p.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                mo16080Q = AbstractC10683h.m17175d(context, (C10679d) m12522p.get(0), c8991t, i10, m15858e);
            }
        } else {
            mo16080Q = f43297a.mo16080Q(context, (C9557e) interfaceC9556d, resources, i10);
            if (c1426f != null) {
                if (mo16080Q != null) {
                    c1426f.m3112d(mo16080Q);
                } else {
                    c1426f.m3111c(-3);
                }
            }
        }
        if (mo16080Q != null) {
            f43298b.m17403c(m16178b(resources, i8, str, i9, i10), mo16080Q);
        }
        return mo16080Q;
    }

    /* renamed from: b */
    public static String m16178b(Resources resources, int i8, String str, int i9, int i10) {
        return resources.getResourcePackageName(i8) + '-' + str + '-' + i9 + '-' + i8 + '-' + i10;
    }
}
