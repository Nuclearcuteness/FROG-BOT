package p055G2;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p064H2.C1426f;
import p129P.AbstractC3489c;
import p172U1.C4694j0;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4724y0;
import p172U1.C4726z0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p199X1.C5611A;
import p199X1.C5612B;
import p199X1.C5614D;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: G2.C */
/* loaded from: classes3.dex */
public final class C1196C implements InterfaceC4653F0 {

    /* renamed from: z */
    public static final ExecutorC1216a f4081z = new ExecutorC1216a();

    /* renamed from: a */
    public final Context f4082a;

    /* renamed from: b */
    public final C1194A f4083b;

    /* renamed from: c */
    public final SparseArray f4084c;

    /* renamed from: d */
    public final boolean f4085d;

    /* renamed from: e */
    public final C1220e f4086e;

    /* renamed from: f */
    public final C1234s f4087f;

    /* renamed from: g */
    public final C5612B f4088g;

    /* renamed from: h */
    public final CopyOnWriteArraySet f4089h;

    /* renamed from: i */
    public C1426f f4090i = new C1426f();

    /* renamed from: j */
    public C4711s f4091j;

    /* renamed from: k */
    public final C4724y0 f4092k;

    /* renamed from: l */
    public final C8354n0 f4093l;

    /* renamed from: m */
    public C5614D f4094m;

    /* renamed from: n */
    public InterfaceC4655G0 f4095n;

    /* renamed from: o */
    public InterfaceC1198E f4096o;

    /* renamed from: p */
    public long f4097p;

    /* renamed from: q */
    public int f4098q;

    /* renamed from: r */
    public Pair f4099r;

    /* renamed from: s */
    public int f4100s;

    /* renamed from: t */
    public int f4101t;

    /* renamed from: u */
    public long f4102u;

    /* renamed from: v */
    public long f4103v;

    /* renamed from: w */
    public boolean f4104w;

    /* renamed from: x */
    public int f4105x;

    /* renamed from: y */
    public int f4106y;

    public C1196C(C1235t c1235t) {
        this.f4082a = (Context) c1235t.f4281o;
        C1194A c1194a = (C1194A) c1235t.f4283q;
        AbstractC3489c.m6427G(c1194a);
        this.f4083b = c1194a;
        this.f4084c = new SparseArray();
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f4093l = C8354n0.f35980q;
        this.f4092k = C4724y0.f18710d;
        this.f4085d = c1235t.f4279m;
        C5612B c5612b = (C5612B) c1235t.f4284r;
        this.f4088g = c5612b;
        this.f4086e = new C1220e((C1200G) c1235t.f4282p, c5612b);
        this.f4087f = new C1234s(this);
        this.f4089h = new CopyOnWriteArraySet();
        this.f4091j = new C4711s(new C4709r());
        this.f4097p = -9223372036854775807L;
        this.f4102u = -9223372036854775807L;
        this.f4103v = -9223372036854775807L;
        this.f4105x = -1;
        this.f4101t = 0;
    }

    /* renamed from: e */
    public static void m2432e(C1196C c1196c, boolean z8) {
        if (c1196c.f4101t == 1) {
            c1196c.f4100s++;
            c1196c.f4086e.mo2509n(z8);
            while (c1196c.f4090i.m3130w() > 1) {
                c1196c.f4090i.m3124q();
            }
            if (c1196c.f4090i.m3130w() == 1) {
                C1195B c1195b = (C1195B) c1196c.f4090i.m3124q();
                c1195b.getClass();
                c1196c.f4097p = c1195b.f4078a;
                c1196c.f4098q = c1195b.f4079b;
                c1196c.m2439h();
            }
            c1196c.f4102u = -9223372036854775807L;
            c1196c.f4103v = -9223372036854775807L;
            c1196c.f4104w = false;
            C5614D c5614d = c1196c.f4094m;
            AbstractC3489c.m6427G(c5614d);
            c5614d.m9245f(new RunnableC1218c(1, c1196c));
        }
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: a */
    public final void mo2433a(C4726z0 c4726z0) {
        Iterator it = this.f4089h.iterator();
        while (it.hasNext()) {
            C1238w c1238w = (C1238w) ((InterfaceC1239x) it.next());
            c1238w.f4298t.execute(new RunnableC1237v(c1238w, c1238w.f4297s, c4726z0, 0));
        }
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: b */
    public final void mo2434b(int i8, int i9) {
        C4709r m7810a = this.f4091j.m7810a();
        m7810a.f18487t = i8;
        m7810a.f18488u = i9;
        this.f4091j = new C4711s(m7810a);
        m2439h();
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: d */
    public final void mo2436d(long j8, boolean z8) {
        if (this.f4100s > 0) {
            return;
        }
        Iterator it = this.f4089h.iterator();
        while (it.hasNext()) {
            C1238w c1238w = (C1238w) ((InterfaceC1239x) it.next());
            InterfaceC1212T interfaceC1212T = c1238w.f4297s;
            Executor executor = c1238w.f4298t;
            Objects.requireNonNull(interfaceC1212T);
            executor.execute(new RunnableC1236u(interfaceC1212T, 0));
        }
        if (z8) {
            InterfaceC1198E interfaceC1198E = this.f4096o;
            if (interfaceC1198E != null) {
                interfaceC1198E.mo2440j(j8, -9223372036854775807L, this.f4091j, null);
                return;
            }
            return;
        }
        this.f4102u = j8;
        C1195B c1195b = (C1195B) this.f4090i.m3125r(j8);
        if (c1195b != null) {
            this.f4097p = c1195b.f4078a;
            this.f4098q = c1195b.f4079b;
            m2439h();
        }
        C1234s c1234s = this.f4087f;
        C1220e c1220e = this.f4086e;
        c1220e.mo2498A(j8, c1234s);
        long j9 = this.f4103v;
        if (j9 == -9223372036854775807L || j8 < j9) {
            return;
        }
        c1220e.mo2505j();
        this.f4104w = true;
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: f */
    public final void mo2437f(float f8) {
        C4709r m7810a = this.f4091j.m7810a();
        m7810a.f18491x = f8;
        this.f4091j = new C4711s(m7810a);
        m2439h();
    }

    /* renamed from: g */
    public final void m2438g(Surface surface, int i8, int i9) {
        InterfaceC4655G0 interfaceC4655G0 = this.f4095n;
        if (interfaceC4655G0 == null) {
            return;
        }
        C1220e c1220e = this.f4086e;
        if (surface != null) {
            interfaceC4655G0.mo7707k(new C4694j0(surface, i8, i9, 0, false));
            c1220e.mo2521z(surface, new C5611A(i8, i9));
        } else {
            interfaceC4655G0.mo7707k(null);
            c1220e.mo2506k();
        }
    }

    /* renamed from: h */
    public final void m2439h() {
        C4711s c4711s = this.f4091j;
        long j8 = this.f4097p;
        int i8 = this.f4098q;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f4086e.mo2512q(i8, j8, c4711s, C8354n0.f35980q);
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: c */
    public final void mo2435c(long j8) {
    }
}
