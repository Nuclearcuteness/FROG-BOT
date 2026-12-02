package p184V4;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3797K2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p350o0.C10333c;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p432y.AbstractC11956J;
import p432y.C11946E;

/* renamed from: V4.u */
/* loaded from: classes3.dex */
public final class C5019u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20345q;

    /* renamed from: r */
    public /* synthetic */ Object f20346r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC11884a f20347s;

    /* renamed from: t */
    public final /* synthetic */ C4902B f20348t;

    /* renamed from: u */
    public final /* synthetic */ EnumC5007q f20349u;

    /* renamed from: v */
    public final /* synthetic */ Object f20350v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC6447b f20351w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f20352x;

    /* renamed from: y */
    public final /* synthetic */ float f20353y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5019u(InterfaceC11884a interfaceC11884a, C4902B c4902b, EnumC5007q enumC5007q, Object obj, InterfaceC6447b interfaceC6447b, InterfaceC5122Z interfaceC5122Z, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20347s = interfaceC11884a;
        this.f20348t = c4902b;
        this.f20349u = enumC5007q;
        this.f20350v = obj;
        this.f20351w = interfaceC6447b;
        this.f20352x = interfaceC5122Z;
        this.f20353y = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5019u) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f20352x;
        C5019u c5019u = new C5019u(this.f20347s, this.f20348t, this.f20349u, this.f20350v, this.f20351w, interfaceC5122Z, this.f20353y, interfaceC2717d);
        c5019u.f20346r = obj;
        return c5019u;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        final int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f20345q;
        C0900B c0900b = C0900B.f3255a;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f20346r;
            final C4902B c4902b = this.f20348t;
            final Object obj2 = this.f20350v;
            final InterfaceC5122Z interfaceC5122Z = this.f20352x;
            final float f8 = this.f20353y;
            final InterfaceC11884a interfaceC11884a = this.f20347s;
            final EnumC5007q enumC5007q = this.f20349u;
            final InterfaceC6447b interfaceC6447b = this.f20351w;
            InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: V4.s
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj3) {
                    ((C11885b) InterfaceC11884a.this).m19065a(0);
                    C4977g c4977g = (C4977g) interfaceC5122Z.getValue();
                    float m16534g = C10333c.m16534g(((C10333c) obj3).f44133a) + interfaceC6447b.mo627y(f8);
                    C4902B c4902b2 = c4902b;
                    EnumC5007q enumC5007q2 = enumC5007q;
                    AbstractC5444k.m9028h(enumC5007q2, "row");
                    Object obj4 = obj2;
                    AbstractC5444k.m9028h(c4977g, "saved");
                    if (c4902b2.m8161d(obj4) != null) {
                        AbstractC7635F.m13243x(c4902b2.f19621b, null, null, new C5034z(c4902b2, null), 3);
                        c4902b2.f19628i.setValue(Boolean.FALSE);
                        c4902b2.f19622c.setValue(c4977g);
                        c4902b2.f19623d.setValue(enumC5007q2);
                        c4902b2.f19624e = obj4;
                        c4902b2.f19625f.m8387g(r4.f1510p);
                        c4902b2.f19626g = m16534g;
                    }
                    return C0900B.f3255a;
                }
            };
            final int i10 = 0;
            InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: V4.t
                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    switch (i10) {
                        case 0:
                            c4902b.m8159b();
                            break;
                        default:
                            c4902b.m8159b();
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
            InterfaceC5040a interfaceC5040a2 = new InterfaceC5040a() { // from class: V4.t
                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    switch (i8) {
                        case 0:
                            c4902b.m8159b();
                            break;
                        default:
                            c4902b.m8159b();
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
            C3797K2 c3797k2 = new C3797K2(1, c4902b);
            this.f20345q = 1;
            float f9 = AbstractC11956J.f50512a;
            Object m11788m = AbstractC6581D.m11788m(c0283n, new C11946E(null, interfaceC5040a, interfaceC5040a2, interfaceC5042c, c3797k2), this);
            if (m11788m != enumC2975a) {
                m11788m = c0900b;
            }
            if (m11788m == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
