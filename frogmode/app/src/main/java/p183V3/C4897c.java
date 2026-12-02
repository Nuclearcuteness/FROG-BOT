package p183V3;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p009B0.C0307x;
import p028D1.RunnableC0541m;
import p047F3.C1077p;
import p129P.AbstractC3487a;
import p137Q0.C3636q;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4503d;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.C4743e;
import p174U3.C4749k;
import p174U3.InterfaceC4740b;
import p174U3.InterfaceC4745g;
import p174U3.RunnableC4750l;
import p188W.C5144k0;
import p210Y3.AbstractC5746c;
import p210Y3.AbstractC5757n;
import p210Y3.C5744a;
import p210Y3.C5745b;
import p210Y3.InterfaceC5752i;
import p247c4.C6494c;
import p247c4.C6503l;
import p247c4.C6505n;
import p247c4.C6507p;
import p247c4.C6510s;
import p256d4.AbstractC6844k;
import p293h7.AbstractC7719z;
import p293h7.InterfaceC7692l0;

/* renamed from: V3.c */
/* loaded from: classes.dex */
public final class C4897c implements InterfaceC4745g, InterfaceC5752i, InterfaceC4740b {

    /* renamed from: A */
    public static final String f19588A = C4521v.m7576g("GreedyScheduler");

    /* renamed from: m */
    public final Context f19589m;

    /* renamed from: o */
    public final C4895a f19591o;

    /* renamed from: p */
    public boolean f19592p;

    /* renamed from: s */
    public final C4743e f19595s;

    /* renamed from: t */
    public final C6494c f19596t;

    /* renamed from: u */
    public final C4500a f19597u;

    /* renamed from: w */
    public Boolean f19599w;

    /* renamed from: x */
    public final C5144k0 f19600x;

    /* renamed from: y */
    public final C6507p f19601y;

    /* renamed from: z */
    public final C4898d f19602z;

    /* renamed from: n */
    public final HashMap f19590n = new HashMap();

    /* renamed from: q */
    public final Object f19593q = new Object();

    /* renamed from: r */
    public final C6505n f19594r = new C6505n(new C1077p(1));

    /* renamed from: v */
    public final HashMap f19598v = new HashMap();

    public C4897c(Context context, C4500a c4500a, C3636q c3636q, C4743e c4743e, C6494c c6494c, C6507p c6507p) {
        this.f19589m = context;
        C4491G c4491g = c4500a.f17421d;
        C0307x c0307x = c4500a.f17424g;
        this.f19591o = new C4895a(this, c0307x, c4491g);
        this.f19602z = new C4898d(c0307x, c6494c);
        this.f19601y = c6507p;
        this.f19600x = new C5144k0(c3636q);
        this.f19597u = c4500a;
        this.f19595s = c4743e;
        this.f19596t = c6494c;
    }

    @Override // p210Y3.InterfaceC5752i
    /* renamed from: a */
    public final void mo8153a(C6510s c6510s, AbstractC5746c abstractC5746c) {
        C6503l m6309N = AbstractC3487a.m6309N(c6510s);
        boolean z8 = abstractC5746c instanceof C5744a;
        C6494c c6494c = this.f19596t;
        C4898d c4898d = this.f19602z;
        String str = f19588A;
        C6505n c6505n = this.f19594r;
        if (z8) {
            if (c6505n.m11357g(m6309N)) {
                return;
            }
            C4521v.m7575e().m7577a(str, "Constraints met: Scheduling work ID " + m6309N);
            C4749k m11364q = c6505n.m11364q(m6309N);
            c4898d.m8157b(m11364q);
            c6494c.getClass();
            ((C6507p) c6494c.f26221n).m11375g(new RunnableC0541m(c6494c, m11364q, null, 2));
            return;
        }
        C4521v.m7575e().m7577a(str, "Constraints not met: Cancelling work ID " + m6309N);
        C4749k m11361m = c6505n.m11361m(m6309N);
        if (m11361m != null) {
            c4898d.m8156a(m11361m);
            int m9547a = ((C5745b) abstractC5746c).m9547a();
            c6494c.getClass();
            c6494c.m11329s(m11361m, m9547a);
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: b */
    public final void mo7841b(String str) {
        Runnable runnable;
        if (this.f19599w == null) {
            this.f19599w = Boolean.valueOf(AbstractC6844k.m12165a(this.f19589m, this.f19597u));
        }
        boolean booleanValue = this.f19599w.booleanValue();
        String str2 = f19588A;
        if (!booleanValue) {
            C4521v.m7575e().m7581f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f19592p) {
            this.f19595s.m7833a(this);
            this.f19592p = true;
        }
        C4521v.m7575e().m7577a(str2, "Cancelling work ID " + str);
        C4895a c4895a = this.f19591o;
        if (c4895a != null && (runnable = (Runnable) c4895a.f19585d.remove(str)) != null) {
            ((Handler) c4895a.f19583b.f990n).removeCallbacks(runnable);
        }
        for (C4749k c4749k : this.f19594r.m11362n(str)) {
            this.f19602z.m8156a(c4749k);
            C6494c c6494c = this.f19596t;
            c6494c.getClass();
            c6494c.m11329s(c4749k, -512);
        }
    }

    @Override // p174U3.InterfaceC4740b
    /* renamed from: c */
    public final void mo7831c(C6503l c6503l, boolean z8) {
        C4749k m11361m = this.f19594r.m11361m(c6503l);
        if (m11361m != null) {
            this.f19602z.m8156a(m11361m);
        }
        m8154f(c6503l);
        if (z8) {
            return;
        }
        synchronized (this.f19593q) {
            this.f19598v.remove(c6503l);
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: d */
    public final void mo7842d(C6510s... c6510sArr) {
        if (this.f19599w == null) {
            this.f19599w = Boolean.valueOf(AbstractC6844k.m12165a(this.f19589m, this.f19597u));
        }
        if (!this.f19599w.booleanValue()) {
            C4521v.m7575e().m7581f(f19588A, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f19592p) {
            this.f19595s.m7833a(this);
            this.f19592p = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C6510s c6510s : c6510sArr) {
            if (!this.f19594r.m11357g(AbstractC3487a.m6309N(c6510s))) {
                long max = Math.max(c6510s.m11393a(), m8155g(c6510s));
                this.f19597u.f17421d.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (c6510s.f26275b == EnumC4493I.f17389m) {
                    if (currentTimeMillis < max) {
                        C4895a c4895a = this.f19591o;
                        if (c4895a != null) {
                            HashMap hashMap = c4895a.f19585d;
                            Runnable runnable = (Runnable) hashMap.remove(c6510s.f26274a);
                            C0307x c0307x = c4895a.f19583b;
                            if (runnable != null) {
                                ((Handler) c0307x.f990n).removeCallbacks(runnable);
                            }
                            RunnableC4750l runnableC4750l = new RunnableC4750l(c4895a, 1, c6510s);
                            hashMap.put(c6510s.f26274a, runnableC4750l);
                            c4895a.f19584c.getClass();
                            ((Handler) c0307x.f990n).postDelayed(runnableC4750l, max - System.currentTimeMillis());
                        }
                    } else if (c6510s.m11394c()) {
                        C4503d c4503d = c6510s.f26283j;
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 23 && c4503d.f17439d) {
                            C4521v.m7575e().m7577a(f19588A, "Ignoring " + c6510s + ". Requires device idle.");
                        } else if (i8 < 24 || !c4503d.m7557a()) {
                            hashSet.add(c6510s);
                            hashSet2.add(c6510s.f26274a);
                        } else {
                            C4521v.m7575e().m7577a(f19588A, "Ignoring " + c6510s + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f19594r.m11357g(AbstractC3487a.m6309N(c6510s))) {
                        C4521v.m7575e().m7577a(f19588A, "Starting work for " + c6510s.f26274a);
                        C6505n c6505n = this.f19594r;
                        c6505n.getClass();
                        C4749k m11364q = c6505n.m11364q(AbstractC3487a.m6309N(c6510s));
                        this.f19602z.m8157b(m11364q);
                        C6494c c6494c = this.f19596t;
                        c6494c.getClass();
                        ((C6507p) c6494c.f26221n).m11375g(new RunnableC0541m(c6494c, m11364q, null, 2));
                    }
                }
            }
        }
        synchronized (this.f19593q) {
            try {
                if (!hashSet.isEmpty()) {
                    C4521v.m7575e().m7577a(f19588A, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        C6510s c6510s2 = (C6510s) it.next();
                        C6503l m6309N = AbstractC3487a.m6309N(c6510s2);
                        if (!this.f19590n.containsKey(m6309N)) {
                            this.f19590n.put(m6309N, AbstractC5757n.m9552a(this.f19600x, c6510s2, (AbstractC7719z) this.f19601y.f26250b, this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: e */
    public final boolean mo7843e() {
        return false;
    }

    /* renamed from: f */
    public final void m8154f(C6503l c6503l) {
        InterfaceC7692l0 interfaceC7692l0;
        synchronized (this.f19593q) {
            interfaceC7692l0 = (InterfaceC7692l0) this.f19590n.remove(c6503l);
        }
        if (interfaceC7692l0 != null) {
            C4521v.m7575e().m7577a(f19588A, "Stopping tracking for " + c6503l);
            interfaceC7692l0.mo13203c(null);
        }
    }

    /* renamed from: g */
    public final long m8155g(C6510s c6510s) {
        long max;
        synchronized (this.f19593q) {
            try {
                C6503l m6309N = AbstractC3487a.m6309N(c6510s);
                C4896b c4896b = (C4896b) this.f19598v.get(m6309N);
                if (c4896b == null) {
                    int i8 = c6510s.f26284k;
                    this.f19597u.f17421d.getClass();
                    c4896b = new C4896b(i8, System.currentTimeMillis());
                    this.f19598v.put(m6309N, c4896b);
                }
                max = (Math.max((c6510s.f26284k - c4896b.f19586a) - 5, 0) * 30000) + c4896b.f19587b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }
}
