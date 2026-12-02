package p150R4;

import java.util.concurrent.CancellationException;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.N */
/* loaded from: classes3.dex */
public final class C3806N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13790q;

    /* renamed from: r */
    public /* synthetic */ Object f13791r;

    /* renamed from: s */
    public final /* synthetic */ int f13792s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f13793t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f13794u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f13795v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f13796w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f13797x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3806N(int i8, C5130d0 c5130d0, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13792s = i8;
        this.f13793t = c5130d0;
        this.f13794u = interfaceC5040a;
        this.f13795v = enumC12436d;
        this.f13796w = interfaceC5122Z;
        this.f13797x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3806N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3806N c3806n = new C3806N(this.f13792s, this.f13793t, this.f13794u, this.f13795v, this.f13796w, this.f13797x, interfaceC2717d);
        c3806n.f13791r = obj;
        return c3806n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13790q;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f13793t;
        int i9 = this.f13792s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                int m8389f = c5130d0.m8389f();
                this.f13790q = 1;
                if (c12221l1.m19418W(i9, m8389f, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = c0900b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            C0812O.f2913a.m1868q(true);
            this.f13794u.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            EnumC3170a enumC3170a = EnumC3170a.f11365D0;
            EnumC12436d enumC12436d = this.f13795v;
            this.f13796w.setValue(AbstractC3656a.m6793R(m1988a, enumC3170a, new Object[]{enumC12436d.f52431m}, AbstractC1125G.m2226e0(new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i9)), new C0911j("progress", new Integer(c5130d0.m8389f())))).m5556e(null));
            this.f13797x.setValue(Boolean.FALSE);
        }
        return c0900b;
    }
}
