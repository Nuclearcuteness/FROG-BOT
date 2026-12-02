package p008B;

import android.os.Build;
import android.view.View;
import com.frogmode.skeleton.R;
import java.util.WeakHashMap;
import p174U3.AbstractC4759u;
import p277g0.AbstractC7361n;
import p277g0.C7349b;
import p334m1.C10110b;
import p384s.C10812C;
import p394t1.AbstractC10944h;
import p394t1.C10946i;
import p394t1.C10955m0;

/* renamed from: B.G0 */
/* loaded from: classes.dex */
public final class C0194G0 {

    /* renamed from: w */
    public static final WeakHashMap f664w = new WeakHashMap();

    /* renamed from: a */
    public final C0218a f665a = C0222c.m555d(4, "captionBar");

    /* renamed from: b */
    public final C0218a f666b;

    /* renamed from: c */
    public final C0218a f667c;

    /* renamed from: d */
    public final C0218a f668d;

    /* renamed from: e */
    public final C0218a f669e;

    /* renamed from: f */
    public final C0218a f670f;

    /* renamed from: g */
    public final C0218a f671g;

    /* renamed from: h */
    public final C0218a f672h;

    /* renamed from: i */
    public final C0218a f673i;

    /* renamed from: j */
    public final C0188D0 f674j;

    /* renamed from: k */
    public final C0184B0 f675k;

    /* renamed from: l */
    public final C0184B0 f676l;

    /* renamed from: m */
    public final C0188D0 f677m;

    /* renamed from: n */
    public final C0188D0 f678n;

    /* renamed from: o */
    public final C0188D0 f679o;

    /* renamed from: p */
    public final C0188D0 f680p;

    /* renamed from: q */
    public final C0188D0 f681q;

    /* renamed from: r */
    public final C0188D0 f682r;

    /* renamed from: s */
    public final C0188D0 f683s;

    /* renamed from: t */
    public final boolean f684t;

    /* renamed from: u */
    public int f685u;

    /* renamed from: v */
    public final RunnableC0221b0 f686v;

    public C0194G0(View view) {
        C0218a m555d = C0222c.m555d(128, "displayCutout");
        this.f666b = m555d;
        C0218a m555d2 = C0222c.m555d(8, "ime");
        this.f667c = m555d2;
        C0218a m555d3 = C0222c.m555d(32, "mandatorySystemGestures");
        this.f668d = m555d3;
        this.f669e = C0222c.m555d(2, "navigationBars");
        this.f670f = C0222c.m555d(1, "statusBars");
        C0218a m555d4 = C0222c.m555d(7, "systemBars");
        this.f671g = m555d4;
        C0218a m555d5 = C0222c.m555d(16, "systemGestures");
        this.f672h = m555d5;
        C0218a m555d6 = C0222c.m555d(64, "tappableElement");
        this.f673i = m555d6;
        C0188D0 c0188d0 = new C0188D0(new C0229f0(0, 0, 0, 0), "waterfall");
        this.f674j = c0188d0;
        this.f675k = new C0184B0(new C0184B0(m555d4, m555d2), m555d);
        this.f676l = new C0184B0(new C0184B0(new C0184B0(m555d6, m555d3), m555d5), c0188d0);
        this.f677m = C0222c.m556e(4, "captionBarIgnoringVisibility");
        this.f678n = C0222c.m556e(2, "navigationBarsIgnoringVisibility");
        this.f679o = C0222c.m556e(1, "statusBarsIgnoringVisibility");
        this.f680p = C0222c.m556e(7, "systemBarsIgnoringVisibility");
        this.f681q = C0222c.m556e(64, "tappableElementIgnoringVisibility");
        this.f682r = C0222c.m556e(8, "imeAnimationTarget");
        this.f683s = C0222c.m556e(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f684t = bool != null ? bool.booleanValue() : true;
        this.f686v = new RunnableC0221b0(this);
    }

    /* renamed from: a */
    public static void m490a(C0194G0 c0194g0, C10955m0 c10955m0) {
        boolean z8 = false;
        c0194g0.f665a.m538f(c10955m0, 0);
        c0194g0.f667c.m538f(c10955m0, 0);
        c0194g0.f666b.m538f(c10955m0, 0);
        c0194g0.f669e.m538f(c10955m0, 0);
        c0194g0.f670f.m538f(c10955m0, 0);
        c0194g0.f671g.m538f(c10955m0, 0);
        c0194g0.f672h.m538f(c10955m0, 0);
        c0194g0.f673i.m538f(c10955m0, 0);
        c0194g0.f668d.m538f(c10955m0, 0);
        c0194g0.f677m.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17841g(4)));
        c0194g0.f678n.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17841g(2)));
        c0194g0.f679o.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17841g(1)));
        c0194g0.f680p.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17841g(7)));
        c0194g0.f681q.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17841g(64)));
        C10946i mo17861e = c10955m0.f46590a.mo17861e();
        if (mo17861e != null) {
            c0194g0.f674j.m488f(AbstractC4759u.m7882Z(Build.VERSION.SDK_INT >= 30 ? C10110b.m16172c(AbstractC10944h.m17857b(mo17861e.f46577a)) : C10110b.f43289e));
        }
        synchronized (AbstractC7361n.f30185b) {
            C10812C c10812c = ((C7349b) AbstractC7361n.f30192i.get()).f30151h;
            if (c10812c != null) {
                if (c10812c.m17358h()) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            AbstractC7361n.m12711a();
        }
    }
}
