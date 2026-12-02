package p009B0;

import androidx.compose.p231ui.input.pointer.PointerHoverIconModifierElement;
import p269f1.AbstractC7080g;
import p295i0.InterfaceC7738q;
import p350o0.C10333c;
import p350o0.C10336f;

/* renamed from: B0.H */
/* loaded from: classes3.dex */
public abstract class AbstractC0277H {

    /* renamed from: a */
    public static final StackTraceElement[] f901a = new StackTraceElement[0];

    /* renamed from: a */
    public static final int m596a(boolean z8, boolean z9) {
        return (z8 ? 1 : 0) | (z9 ? 2 : 0);
    }

    /* renamed from: b */
    public static final boolean m597b(C0305v c0305v) {
        return !c0305v.f980h && c0305v.f976d;
    }

    /* renamed from: c */
    public static final boolean m598c(C0305v c0305v) {
        return (c0305v.m706m() || !c0305v.f980h || c0305v.f976d) ? false : true;
    }

    /* renamed from: d */
    public static final boolean m599d(C0305v c0305v) {
        return c0305v.f980h && !c0305v.f976d;
    }

    /* renamed from: e */
    public static final boolean m600e(int i8, int i9) {
        return i8 == i9;
    }

    /* renamed from: f */
    public static final boolean m601f(int i8) {
        return (i8 & 2) != 0;
    }

    /* renamed from: g */
    public static final boolean m602g(int i8) {
        return (i8 & 1) != 0;
    }

    /* renamed from: h */
    public static final boolean m603h(C0305v c0305v, long j8) {
        long j9 = c0305v.f975c;
        float m16533f = C10333c.m16533f(j9);
        float m16534g = C10333c.m16534g(j9);
        return m16533f < 0.0f || m16533f > ((float) ((int) (j8 >> 32))) || m16534g < 0.0f || m16534g > ((float) ((int) (j8 & 4294967295L)));
    }

    /* renamed from: i */
    public static final boolean m604i(C0305v c0305v, long j8, long j9) {
        if (c0305v.f981i != 1) {
            return m603h(c0305v, j8);
        }
        long j10 = c0305v.f975c;
        float m16533f = C10333c.m16533f(j10);
        float m16534g = C10333c.m16534g(j10);
        return m16533f < (-C10336f.m16555e(j9)) || m16533f > C10336f.m16555e(j9) + ((float) ((int) (j8 >> 32))) || m16534g < (-C10336f.m16552b(j9)) || m16534g > C10336f.m16552b(j9) + ((float) ((int) (j8 & 4294967295L)));
    }

    /* renamed from: j */
    public static InterfaceC7738q m605j(InterfaceC7738q interfaceC7738q, C0284a c0284a) {
        return interfaceC7738q.mo483j(new PointerHoverIconModifierElement(c0284a));
    }

    /* renamed from: k */
    public static final InterfaceC7738q m606k(InterfaceC7738q interfaceC7738q, AbstractC7080g abstractC7080g) {
        C0272C c0272c = new C0272C();
        c0272c.f891m = new C0273D(abstractC7080g, 0);
        C0275F c0275f = new C0275F();
        C0275F c0275f2 = c0272c.f892n;
        if (c0275f2 != null) {
            c0275f2.f899n = null;
        }
        c0272c.f892n = c0275f;
        c0275f.f899n = c0272c;
        abstractC7080g.setOnRequestDisallowInterceptTouchEvent$ui_release(c0275f);
        return interfaceC7738q.mo483j(c0272c);
    }

    /* renamed from: l */
    public static final long m607l(C0305v c0305v, boolean z8) {
        long m16536i = C10333c.m16536i(c0305v.f975c, c0305v.f979g);
        if (z8 || !c0305v.m706m()) {
            return m16536i;
        }
        return 0L;
    }

    /* renamed from: m */
    public static final boolean m608m(C0305v c0305v) {
        return !C10333c.m16530c(m607l(c0305v, true), 0L);
    }
}
