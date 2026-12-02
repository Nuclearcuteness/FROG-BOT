package p078J;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.relocation.AbstractC6083a;
import p017C.C0399L;
import p041E6.C0900B;
import p041E6.C0907f;
import p044F0.C1043t;
import p052G.C1168c;
import p112N.C3117N;
import p137Q0.C3616L;
import p137Q0.C3617M;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p189W0.C5176B;
import p189W0.C5184J;
import p189W0.InterfaceC5186L;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p432y.EnumC11999d0;

/* renamed from: J.z */
/* loaded from: classes3.dex */
public final class C1895z extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ boolean f6832A;

    /* renamed from: B */
    public final /* synthetic */ AbstractC5445l f6833B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5207u f6834C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC6447b f6835D;

    /* renamed from: n */
    public final /* synthetic */ C1860h0 f6836n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f6837o;

    /* renamed from: p */
    public final /* synthetic */ int f6838p;

    /* renamed from: q */
    public final /* synthetic */ int f6839q;

    /* renamed from: r */
    public final /* synthetic */ C1821N0 f6840r;

    /* renamed from: s */
    public final /* synthetic */ C5176B f6841s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5186L f6842t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7738q f6843u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC7738q f6844v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC7738q f6845w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC7738q f6846x;

    /* renamed from: y */
    public final /* synthetic */ C1168c f6847y;

    /* renamed from: z */
    public final /* synthetic */ C3117N f6848z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1895z(C1860h0 c1860h0, C3617M c3617m, int i8, int i9, C1821N0 c1821n0, C5176B c5176b, InterfaceC5186L interfaceC5186L, InterfaceC7738q interfaceC7738q, InterfaceC7738q interfaceC7738q2, InterfaceC7738q interfaceC7738q3, InterfaceC7738q interfaceC7738q4, C1168c c1168c, C3117N c3117n, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5207u interfaceC5207u, InterfaceC6447b interfaceC6447b) {
        super(2);
        this.f6836n = c1860h0;
        this.f6837o = c3617m;
        this.f6838p = i8;
        this.f6839q = i9;
        this.f6840r = c1821n0;
        this.f6841s = c5176b;
        this.f6842t = interfaceC5186L;
        this.f6843u = interfaceC7738q;
        this.f6844v = interfaceC7738q2;
        this.f6845w = interfaceC7738q3;
        this.f6846x = interfaceC7738q4;
        this.f6847y = c1168c;
        this.f6848z = c3117n;
        this.f6832A = z8;
        this.f6833B = (AbstractC5445l) interfaceC5042c;
        this.f6834C = interfaceC5207u;
        this.f6835D = interfaceC6447b;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7738q c1844z0;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C1860h0 c1860h0 = this.f6836n;
            InterfaceC7738q m10218i = AbstractC6079e.m10218i(c7735n, ((C6450e) c1860h0.f6648g.getValue()).f25985m, 0.0f, 2);
            int i8 = this.f6838p;
            int i9 = this.f6839q;
            C3617M c3617m = this.f6837o;
            InterfaceC7738q m13358a = AbstractC7739r.m13358a(m10218i, new C1839X(i8, i9, c3617m));
            boolean m8524i = c5155q.m8524i(c1860h0);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C0399L(6, c1860h0);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            C1821N0 c1821n0 = this.f6840r;
            EnumC11999d0 enumC11999d0 = (EnumC11999d0) c1821n0.f6528e.getValue();
            C5176B c5176b = this.f6841s;
            int i10 = C3616L.f13120c;
            long j8 = c5176b.f20868b;
            int i11 = (int) (j8 >> 32);
            long j9 = c1821n0.f6527d;
            if (i11 == ((int) (j9 >> 32)) && (i11 = (int) (j8 & 4294967295L)) == ((int) (j9 & 4294967295L))) {
                i11 = C3616L.m6720e(j8);
            }
            c1821n0.f6527d = j8;
            C5184J m3894a = AbstractC1842Y0.m3894a(this.f6842t, c5176b.f20867a);
            int ordinal = enumC11999d0.ordinal();
            if (ordinal == 0) {
                c1844z0 = new C1844Z0(c1821n0, i11, m3894a, interfaceC5040a);
            } else {
                if (ordinal != 1) {
                    throw new C0907f();
                }
                c1844z0 = new C1843Z(c1821n0, i11, m3894a, interfaceC5040a);
            }
            AbstractC7972S3.m13588c(AbstractC6083a.m10240a(AbstractC7739r.m13358a(AbstractC10102f.m16048O(m13358a).mo483j(c1844z0).mo483j(this.f6843u).mo483j(this.f6844v), new C1043t(2, c3617m)).mo483j(this.f6845w).mo483j(this.f6846x), this.f6847y), AbstractC6929b.m12224b(-363167407, new C1893y(this.f6848z, c1860h0, this.f6832A, (InterfaceC5042c) this.f6833B, c5176b, this.f6834C, this.f6835D, this.f6839q), c5155q), c5155q, 48);
        }
        return C0900B.f3255a;
    }
}
