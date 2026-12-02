package p150R4;

import java.util.List;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.E */
/* loaded from: classes3.dex */
public final class C3770E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13646q;

    /* renamed from: r */
    public /* synthetic */ Object f13647r;

    /* renamed from: s */
    public final /* synthetic */ int f13648s;

    /* renamed from: t */
    public final /* synthetic */ String f13649t;

    /* renamed from: u */
    public final /* synthetic */ EnumC12436d f13650u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f13651v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5040a f13652w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f13653x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f13654y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3770E(int i8, String str, EnumC12436d enumC12436d, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13648s = i8;
        this.f13649t = str;
        this.f13650u = enumC12436d;
        this.f13651v = interfaceC5042c;
        this.f13652w = interfaceC5040a;
        this.f13653x = interfaceC5122Z;
        this.f13654y = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3770E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3770E c3770e = new C3770E(this.f13648s, this.f13649t, this.f13650u, this.f13651v, this.f13652w, this.f13653x, this.f13654y, interfaceC2717d);
        c3770e.f13647r = obj;
        return c3770e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13646q;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f13649t;
        int i9 = this.f13648s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f13646q = 1;
                if (c12221l1.m19435j0(i9, this, str) == enumC2975a) {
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
        boolean z8 = m7903z instanceof C0913l;
        EnumC12436d enumC12436d = this.f13650u;
        if (!z8) {
            C0812O c0812o = C0812O.f2913a;
            C0812O.m1866w(i9, str);
            if (!str.equals("CURRENT") && !str.equals("REPEATING")) {
                C0812O.m1861r(i9, true);
            }
            c0812o.m1868q(true);
            AbstractC10303E.m16442F(AbstractC5147m.m8450u("Player list status confirmed service=", i9, enumC12436d.f52431m, " id=", " status="), str, C3057n0.f11008a);
            this.f13651v.mo350c(str);
            this.f13652w.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            String m5556e = AbstractC3656a.m6793R(m1988a, EnumC3170a.f11439x0, new Object[]{enumC12436d.f52431m}, AbstractC1125G.m2226e0(new C0911j("from", "player"), new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i9)), new C0911j("status", str))).m5556e(null);
            List list = AbstractC3774F.f13662a;
            this.f13653x.setValue(m5556e);
            this.f13654y.setValue(null);
        }
        return c0900b;
    }
}
