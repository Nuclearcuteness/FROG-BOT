package p387s2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import p003A2.C0039H;
import p129P.AbstractC3489c;
import p148R2.C3752a;
import p172U1.C4667S;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5617G;
import p271f3.AbstractC7166j;
import p279g2.AbstractC7434f;
import p403u3.C11272S;

/* renamed from: s2.c */
/* loaded from: classes3.dex */
public final class C10875c extends AbstractC7434f implements Handler.Callback {

    /* renamed from: E */
    public final C10873a f46271E;

    /* renamed from: F */
    public final InterfaceC10874b f46272F;

    /* renamed from: G */
    public final Handler f46273G;

    /* renamed from: H */
    public final C3752a f46274H;

    /* renamed from: I */
    public AbstractC4881d f46275I;

    /* renamed from: J */
    public boolean f46276J;

    /* renamed from: K */
    public boolean f46277K;

    /* renamed from: L */
    public long f46278L;

    /* renamed from: M */
    public C4667S f46279M;

    /* renamed from: N */
    public long f46280N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10875c(InterfaceC10874b interfaceC10874b, Looper looper) {
        super(5);
        Handler handler;
        C10873a c10873a = C10873a.f46270a;
        this.f46272F = interfaceC10874b;
        if (looper == null) {
            handler = null;
        } else {
            String str = AbstractC5617G.f22445a;
            handler = new Handler(looper, this);
        }
        this.f46273G = handler;
        this.f46271E = c10873a;
        this.f46274H = new C3752a(1);
        this.f46280N = -9223372036854775807L;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        this.f46279M = null;
        this.f46275I = null;
        this.f46280N = -9223372036854775807L;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        this.f46279M = null;
        this.f46276J = false;
        this.f46277K = false;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: O */
    public final void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        this.f46275I = this.f46271E.m17554a(c4711sArr[0]);
        C4667S c4667s = this.f46279M;
        if (c4667s != null) {
            long j10 = this.f46280N;
            long j11 = c4667s.f18236b;
            long j12 = (j10 + j11) - j9;
            if (j11 != j12) {
                c4667s = new C4667S(j12, c4667s.f18235a);
            }
            this.f46279M = c4667s;
        }
        this.f46280N = j9;
    }

    /* renamed from: R */
    public final void m17556R(C4667S c4667s, ArrayList arrayList) {
        int i8 = 0;
        while (true) {
            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
            if (i8 >= interfaceC4666QArr.length) {
                return;
            }
            C4711s mo7208b = interfaceC4666QArr[i8].mo7208b();
            if (mo7208b != null) {
                C10873a c10873a = this.f46271E;
                if (c10873a.m17555b(mo7208b)) {
                    AbstractC4881d m17554a = c10873a.m17554a(mo7208b);
                    byte[] mo7209c = interfaceC4666QArr[i8].mo7209c();
                    mo7209c.getClass();
                    C3752a c3752a = this.f46274H;
                    c3752a.mo12234f();
                    c3752a.m12236h(mo7209c.length);
                    c3752a.f27786q.put(mo7209c);
                    c3752a.m12237i();
                    C4667S m8121m = m17554a.m8121m(c3752a);
                    if (m8121m != null) {
                        m17556R(m8121m, arrayList);
                    }
                    i8++;
                }
            }
            arrayList.add(interfaceC4666QArr[i8]);
            i8++;
        }
    }

    /* renamed from: S */
    public final long m17557S(long j8) {
        AbstractC3489c.m6426F(j8 != -9223372036854775807L);
        AbstractC3489c.m6426F(this.f46280N != -9223372036854775807L);
        return j8 - this.f46280N;
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        return true;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        return this.f46277K;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    public final void mo1096h(long j8, long j9) {
        boolean z8 = true;
        while (z8) {
            if (!this.f46276J && this.f46279M == null) {
                C3752a c3752a = this.f46274H;
                c3752a.mo12234f();
                C11272S c11272s = this.f30583o;
                c11272s.m18497B();
                int m12930Q = m12930Q(c11272s, c3752a, 0);
                if (m12930Q == -4) {
                    if (c3752a.m9532d(4)) {
                        this.f46276J = true;
                    } else if (c3752a.f27788s >= this.f30592x) {
                        c3752a.f13565v = this.f46278L;
                        c3752a.m12237i();
                        AbstractC4881d abstractC4881d = this.f46275I;
                        String str = AbstractC5617G.f22445a;
                        C4667S m8121m = abstractC4881d.m8121m(c3752a);
                        if (m8121m != null) {
                            ArrayList arrayList = new ArrayList(m8121m.f18235a.length);
                            m17556R(m8121m, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f46279M = new C4667S(m17557S(c3752a.f27788s), (InterfaceC4666Q[]) arrayList.toArray(new InterfaceC4666Q[0]));
                            }
                        }
                    }
                } else if (m12930Q == -5) {
                    C4711s c4711s = (C4711s) c11272s.f47927o;
                    c4711s.getClass();
                    this.f46278L = c4711s.f18569s;
                }
            }
            C4667S c4667s = this.f46279M;
            if (c4667s == null || c4667s.f18236b > m17557S(j8)) {
                z8 = false;
            } else {
                C4667S c4667s2 = this.f46279M;
                Handler handler = this.f46273G;
                if (handler != null) {
                    handler.obtainMessage(1, c4667s2).sendToTarget();
                } else {
                    this.f46272F.mo12775o(c4667s2);
                }
                this.f46279M = null;
                z8 = true;
            }
            if (this.f46276J && this.f46279M == null) {
                this.f46277K = true;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        this.f46272F.mo12775o((C4667S) message.obj);
        return true;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        if (this.f46271E.m17555b(c4711s)) {
            return AbstractC7166j.m12515i(c4711s.f18549O == 0 ? 4 : 2, 0, 0, 0);
        }
        return AbstractC7166j.m12515i(0, 0, 0, 0);
    }
}
