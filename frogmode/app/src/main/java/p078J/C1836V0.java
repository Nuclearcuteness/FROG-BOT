package p078J;

import android.content.IntentSender;
import android.util.SparseArray;
import p172U1.C4711s;
import p186V6.InterfaceC5040a;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p208Y1.C5723d;
import p246c3.InterfaceC6472b;
import p276g.C7339j;

/* renamed from: J.V0 */
/* loaded from: classes3.dex */
public final class C1836V0 implements InterfaceC5207u, InterfaceC6472b {

    /* renamed from: a */
    public int f6570a;

    /* renamed from: b */
    public int f6571b;

    /* renamed from: c */
    public final Object f6572c;

    public C1836V0(IntentSender intentSender) {
        AbstractC5444k.m9028h(intentSender, "intentSender");
        this.f6572c = intentSender;
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: a */
    public int mo3882a() {
        return this.f6570a;
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: b */
    public int mo3883b() {
        return this.f6571b;
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: c */
    public int mo3884c() {
        int i8 = this.f6570a;
        return i8 == -1 ? ((C5642y) this.f6572c).m9400F() : i8;
    }

    @Override // p189W0.InterfaceC5207u
    /* renamed from: d */
    public int mo3885d(int i8) {
        int mo3885d = ((InterfaceC5207u) this.f6572c).mo3885d(i8);
        if (i8 >= 0 && i8 <= this.f6571b) {
            AbstractC1842Y0.m3896c(mo3885d, this.f6570a, i8);
        }
        return mo3885d;
    }

    @Override // p189W0.InterfaceC5207u
    /* renamed from: e */
    public int mo3886e(int i8) {
        int mo3886e = ((InterfaceC5207u) this.f6572c).mo3886e(i8);
        if (i8 >= 0 && i8 <= this.f6570a) {
            AbstractC1842Y0.m3895b(mo3886e, this.f6571b, i8);
        }
        return mo3886e;
    }

    /* renamed from: f */
    public C7339j m3887f() {
        return new C7339j((IntentSender) this.f6572c, null, this.f6570a, this.f6571b);
    }

    /* renamed from: g */
    public int m3888g() {
        return this.f6571b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.a, W6.l] */
    /* renamed from: h */
    public InterfaceC5040a m3889h() {
        return (AbstractC5445l) this.f6572c;
    }

    /* renamed from: i */
    public int m3890i() {
        return this.f6570a;
    }

    /* renamed from: j */
    public void m3891j(int i8, int i9) {
        this.f6571b = i8;
        this.f6570a = i9;
    }

    public C1836V0(InterfaceC5207u interfaceC5207u, int i8, int i9) {
        this.f6572c = interfaceC5207u;
        this.f6570a = i8;
        this.f6571b = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1836V0(int i8, int i9, InterfaceC5040a interfaceC5040a) {
        this.f6570a = i8;
        this.f6571b = i9;
        this.f6572c = (AbstractC5445l) interfaceC5040a;
    }

    public C1836V0(int i8, int i9, SparseArray sparseArray) {
        this.f6570a = i8;
        this.f6571b = i9;
        this.f6572c = sparseArray;
    }

    public C1836V0(C5723d c5723d, C4711s c4711s) {
        C5642y c5642y = c5723d.f22680o;
        this.f6572c = c5642y;
        c5642y.m9408N(12);
        int m9400F = c5642y.m9400F();
        if ("audio/raw".equals(c4711s.f18564n)) {
            int m9316v = AbstractC5617G.m9316v(c4711s.f18542H) * c4711s.f18540F;
            if (m9400F == 0 || m9400F % m9316v != 0) {
                AbstractC5622e.m9364k("BoxParsers", "Audio sample size mismatch. stsd sample size: " + m9316v + ", stsz sample size: " + m9400F);
                m9400F = m9316v;
            }
        }
        this.f6570a = m9400F == 0 ? -1 : m9400F;
        this.f6571b = c5642y.m9400F();
    }
}
