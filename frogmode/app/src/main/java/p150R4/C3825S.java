package p150R4;

import java.util.LinkedHashMap;
import java.util.Map;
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
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.S */
/* loaded from: classes3.dex */
public final class C3825S extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13884q;

    /* renamed from: r */
    public /* synthetic */ Object f13885r;

    /* renamed from: s */
    public final /* synthetic */ int f13886s;

    /* renamed from: t */
    public final /* synthetic */ int f13887t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f13888u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f13889v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f13890w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f13891x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3825S(int i8, int i9, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13886s = i8;
        this.f13887t = i9;
        this.f13888u = interfaceC5040a;
        this.f13889v = enumC12436d;
        this.f13890w = interfaceC5122Z;
        this.f13891x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3825S) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3825S c3825s = new C3825S(this.f13886s, this.f13887t, this.f13888u, this.f13889v, this.f13890w, this.f13891x, interfaceC2717d);
        c3825s.f13885r = obj;
        return c3825s;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13884q;
        C0900B c0900b = C0900B.f3255a;
        int i9 = this.f13887t;
        int i10 = this.f13886s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f13884q = 1;
                if (c12221l1.m19433i0(i10, i9, this) == enumC2975a) {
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
            C0812O c0812o = C0812O.f2913a;
            C9528m0 c9528m0 = C0812O.f2927o;
            LinkedHashMap m2235n0 = AbstractC1125G.m2235n0((Map) c9528m0.getValue());
            Integer valueOf = Integer.valueOf(i10);
            c9528m0.m15773k(null, m2235n0);
            C0812O.m1860p(m2235n0);
            this.f13888u.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11363C0;
            EnumC12436d enumC12436d = this.f13889v;
            this.f13890w.setValue(AbstractC3656a.m6793R(m1988a, enumC3170a, new Object[]{enumC12436d.f52431m}, AbstractC1125G.m2226e0(new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i10)), new C0911j("score", new Integer(i9)))).m5556e(null));
            this.f13891x.setValue(null);
        }
        return c0900b;
    }
}
