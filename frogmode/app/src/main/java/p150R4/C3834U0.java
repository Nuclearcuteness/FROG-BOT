package p150R4;

import java.util.List;
import p039E4.C0799B;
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
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.U0 */
/* loaded from: classes3.dex */
public final class C3834U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13925q;

    /* renamed from: r */
    public /* synthetic */ Object f13926r;

    /* renamed from: s */
    public final /* synthetic */ C0799B f13927s;

    /* renamed from: t */
    public final /* synthetic */ String f13928t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f13929u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f13930v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f13931w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f13932x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3834U0(C0799B c0799b, String str, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13927s = c0799b;
        this.f13928t = str;
        this.f13929u = interfaceC5040a;
        this.f13930v = enumC12436d;
        this.f13931w = interfaceC5122Z;
        this.f13932x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3834U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3834U0 c3834u0 = new C3834U0(this.f13927s, this.f13928t, this.f13929u, this.f13930v, this.f13931w, this.f13932x, interfaceC2717d);
        c3834u0.f13926r = obj;
        return c3834u0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13925q;
        C0900B c0900b = C0900B.f3255a;
        String str2 = this.f13928t;
        C0799B c0799b = this.f13927s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                int i9 = c0799b.f2861a;
                this.f13925q = 1;
                if (c12221l1.m19435j0(i9, this, str2) == enumC2975a) {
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
            C0812O.m1866w(c0799b.f2861a, str2);
            if (!str2.equals("CURRENT") && !str2.equals("REPEATING")) {
                C0812O.m1861r(c0799b.f2861a, true);
            }
            c0812o.m1868q(true);
            this.f13929u.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11439x0;
            EnumC12436d enumC12436d = this.f13930v;
            Object[] objArr = {enumC12436d != null ? enumC12436d.f52431m : "your list"};
            C0911j c0911j = new C0911j("from", "continue_watching");
            if (enumC12436d == null || (str = enumC12436d.name()) == null) {
                str = "none";
            }
            String m5556e = AbstractC3656a.m6793R(m1988a, enumC3170a, objArr, AbstractC1125G.m2226e0(c0911j, new C0911j("service", str), new C0911j("anilistId", new Integer(c0799b.f2861a)), new C0911j("status", str2))).m5556e(null);
            List list = AbstractC3838V0.f13944a;
            this.f13931w.setValue(m5556e);
            this.f13932x.setValue(null);
        }
        return c0900b;
    }
}
