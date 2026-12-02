package p329l5;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.List;
import p009B0.C0283N;
import p009B0.C0305v;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p359p0.C10550z;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p432y.AbstractC11956J;
import p432y.C11946E;

/* renamed from: l5.g3 */
/* loaded from: classes3.dex */
public final class C9883g3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f42112A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f42113B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f42114C;

    /* renamed from: D */
    public final /* synthetic */ float f42115D;

    /* renamed from: E */
    public final /* synthetic */ float f42116E;

    /* renamed from: q */
    public int f42117q;

    /* renamed from: r */
    public /* synthetic */ Object f42118r;

    /* renamed from: s */
    public final /* synthetic */ float f42119s;

    /* renamed from: t */
    public final /* synthetic */ float f42120t;

    /* renamed from: u */
    public final /* synthetic */ int f42121u;

    /* renamed from: v */
    public final /* synthetic */ float f42122v;

    /* renamed from: w */
    public final /* synthetic */ int f42123w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42124x;

    /* renamed from: y */
    public final /* synthetic */ C9402s0 f42125y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC11884a f42126z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9883g3(float f8, float f9, int i8, float f10, int i9, InterfaceC5122Z interfaceC5122Z, C9402s0 c9402s0, InterfaceC11884a interfaceC11884a, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, float f11, float f12, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42119s = f8;
        this.f42120t = f9;
        this.f42121u = i8;
        this.f42122v = f10;
        this.f42123w = i9;
        this.f42124x = interfaceC5122Z;
        this.f42125y = c9402s0;
        this.f42126z = interfaceC11884a;
        this.f42112A = interfaceC5122Z2;
        this.f42113B = interfaceC5122Z3;
        this.f42114C = interfaceC5122Z4;
        this.f42115D = f11;
        this.f42116E = f12;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9883g3) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9883g3 c9883g3 = new C9883g3(this.f42119s, this.f42120t, this.f42121u, this.f42122v, this.f42123w, this.f42124x, this.f42125y, this.f42126z, this.f42112A, this.f42113B, this.f42114C, this.f42115D, this.f42116E, interfaceC2717d);
        c9883g3.f42118r = obj;
        return c9883g3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42117q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f42118r;
            final InterfaceC5122Z interfaceC5122Z = this.f42124x;
            final C9402s0 c9402s0 = this.f42125y;
            final float f8 = this.f42119s;
            final float f9 = this.f42120t;
            final int i9 = this.f42121u;
            final float f10 = this.f42122v;
            final int i10 = this.f42123w;
            final InterfaceC11884a interfaceC11884a = this.f42126z;
            final InterfaceC5122Z interfaceC5122Z2 = this.f42112A;
            final InterfaceC5122Z interfaceC5122Z3 = this.f42113B;
            final InterfaceC5122Z interfaceC5122Z4 = this.f42114C;
            InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: l5.e3
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj2) {
                    C10333c c10333c = (C10333c) obj2;
                    float m16533f = C10333c.m16533f(c10333c.f44133a);
                    float f11 = f8;
                    float f12 = f9;
                    float f13 = f11 + f12;
                    int i11 = i9;
                    int m6301E = AbstractC3487a.m6301E((int) (m16533f / f13), 0, i11 - 1);
                    long j8 = c10333c.f44133a;
                    float m16534g = C10333c.m16534g(j8);
                    float f14 = f10 + f12;
                    int m6301E2 = (AbstractC3487a.m6301E((int) (m16534g / f14), 0, i10 - 1) * i11) + m6301E;
                    C10550z c10550z = AbstractC9901i3.f42206a;
                    EnumC9062H4 enumC9062H4 = (EnumC9062H4) AbstractC1147p.m2302N0(m6301E2, (List) interfaceC5122Z.getValue());
                    if (enumC9062H4 != null) {
                        interfaceC5122Z2.setValue(enumC9062H4);
                        C10333c c10333c2 = new C10333c(AbstractC10102f.m16042I(f13 * (m6301E2 % i11), f14 * (m6301E2 / i11)));
                        InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z5.setValue(c10333c2);
                        interfaceC5122Z4.setValue(new C10333c(C10333c.m16536i(j8, ((C10333c) interfaceC5122Z5.getValue()).f44133a)));
                        c9402s0.f39688g.f37924a = 0;
                        ((C11885b) interfaceC11884a).m19065a(0);
                    }
                    return C0900B.f3255a;
                }
            };
            C9935m1 c9935m1 = new C9935m1(11, interfaceC5122Z2);
            C9935m1 c9935m12 = new C9935m1(12, interfaceC5122Z2);
            final float f11 = this.f42115D;
            final float f12 = this.f42116E;
            InterfaceC5044e interfaceC5044e = new InterfaceC5044e() { // from class: l5.f3
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    C0305v c0305v = (C0305v) obj2;
                    C10550z c10550z = AbstractC9901i3.f42206a;
                    EnumC9062H4 enumC9062H4 = (EnumC9062H4) InterfaceC5122Z.this.getValue();
                    if (enumC9062H4 != null) {
                        long m16536i = C10333c.m16536i(c0305v.f975c, ((C10333c) interfaceC5122Z4.getValue()).f44133a);
                        float m16533f = C10333c.m16533f(m16536i);
                        float f13 = f11;
                        float f14 = f8;
                        float f15 = f13 - f14;
                        if (f15 < 0.0f) {
                            f15 = 0.0f;
                        }
                        float m6300D = AbstractC3487a.m6300D(m16533f, 0.0f, f15);
                        float m16534g = C10333c.m16534g(m16536i);
                        float f16 = f12;
                        float f17 = f10;
                        float f18 = f16 - f17;
                        if (f18 < 0.0f) {
                            f18 = 0.0f;
                        }
                        C10333c c10333c = new C10333c(AbstractC10102f.m16042I(m6300D, AbstractC3487a.m6300D(m16534g, 0.0f, f18)));
                        InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z5.setValue(c10333c);
                        float f19 = 2;
                        long m16537j = C10333c.m16537j(((C10333c) interfaceC5122Z5.getValue()).f44133a, AbstractC10102f.m16042I(f14 / f19, f17 / f19));
                        float m16533f2 = C10333c.m16533f(m16537j);
                        float f20 = f9;
                        int i11 = (int) (m16533f2 / (f14 + f20));
                        int i12 = i9;
                        int m6301E = (AbstractC3487a.m6301E((int) (C10333c.m16534g(m16537j) / (f17 + f20)), 0, i10 - 1) * i12) + AbstractC3487a.m6301E(i11, 0, i12 - 1);
                        int m2344g0 = AbstractC1148q.m2344g0((List) interfaceC5122Z.getValue());
                        if (m6301E > m2344g0) {
                            m6301E = m2344g0;
                        }
                        c9402s0.m15640j(enumC9062H4, m6301E);
                        c0305v.m695a();
                    }
                    return C0900B.f3255a;
                }
            };
            this.f42117q = 1;
            float f13 = AbstractC11956J.f50512a;
            Object m11788m = AbstractC6581D.m11788m(c0283n, new C11946E(null, c9935m1, c9935m12, interfaceC5042c, interfaceC5044e), this);
            if (m11788m != enumC2975a) {
                m11788m = c0900b;
            }
            if (m11788m == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
