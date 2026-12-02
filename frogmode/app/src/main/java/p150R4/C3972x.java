package p150R4;

import p008B.AbstractC0203L;
import p039E4.C0812O;
import p039E4.C0854p0;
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
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.x */
/* loaded from: classes3.dex */
public final class C3972x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5040a f14610A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f14611B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f14612C;

    /* renamed from: q */
    public int f14613q;

    /* renamed from: r */
    public /* synthetic */ Object f14614r;

    /* renamed from: s */
    public final /* synthetic */ String f14615s;

    /* renamed from: t */
    public final /* synthetic */ boolean f14616t;

    /* renamed from: u */
    public final /* synthetic */ int f14617u;

    /* renamed from: v */
    public final /* synthetic */ Integer f14618v;

    /* renamed from: w */
    public final /* synthetic */ C0854p0 f14619w;

    /* renamed from: x */
    public final /* synthetic */ String f14620x;

    /* renamed from: y */
    public final /* synthetic */ EnumC12436d f14621y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5040a f14622z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3972x(String str, boolean z8, int i8, Integer num, C0854p0 c0854p0, String str2, EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14615s = str;
        this.f14616t = z8;
        this.f14617u = i8;
        this.f14618v = num;
        this.f14619w = c0854p0;
        this.f14620x = str2;
        this.f14621y = enumC12436d;
        this.f14622z = interfaceC5040a;
        this.f14610A = interfaceC5040a2;
        this.f14611B = interfaceC5122Z;
        this.f14612C = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3972x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3972x c3972x = new C3972x(this.f14615s, this.f14616t, this.f14617u, this.f14618v, this.f14619w, this.f14620x, this.f14621y, this.f14622z, this.f14610A, this.f14611B, this.f14612C, interfaceC2717d);
        c3972x.f14614r = obj;
        return c3972x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0055, code lost:
    
        if (r5.m19435j0(r8, r17, r9) == r0) goto L29;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        char c6;
        C0854p0 c0854p0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14613q;
        C0900B c0900b = C0900B.f3255a;
        int i9 = this.f14617u;
        String str = this.f14615s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Integer num = this.f14618v;
                if (AbstractC5444k.m9023c(str, "COMPLETED") && this.f14616t) {
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    this.f14613q = 1;
                    if (c12221l1.m19419X(i9, true, num, this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    C12221l1 c12221l12 = AbstractC10102f.f43269a;
                    if (c12221l12 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    this.f14613q = 2;
                }
            } else {
                if (i8 != 1 && i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = c0900b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        boolean z8 = m7903z instanceof C0913l;
        EnumC12436d enumC12436d = this.f14621y;
        String str2 = this.f14620x;
        if (z8) {
            c6 = 0;
        } else {
            C0812O c0812o = C0812O.f2913a;
            C0812O.m1866w(i9, str);
            if (!AbstractC5444k.m9023c(str, "CURRENT") && !AbstractC5444k.m9023c(str, "REPEATING")) {
                C0812O.m1861r(i9, true);
            }
            AbstractC5444k.m9028h(str, "status");
            if (!str.equals("PLANNING") && (c0854p0 = this.f14619w) != null) {
                C0812O.m1864u(c0854p0);
            }
            c0812o.m1868q(true);
            C3057n0 c3057n0 = C3057n0.f11008a;
            c6 = 0;
            StringBuilder m519t = AbstractC0203L.m519t("List status confirmed from=", str2, " service=", enumC12436d.f52431m, " id=");
            m519t.append(i9);
            m519t.append(" status=");
            m519t.append(str);
            c3057n0.m5415e(m519t.toString());
            this.f14622z.mo15a();
            this.f14610A.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11439x0;
            Object[] objArr = new Object[1];
            objArr[c6] = enumC12436d.f52431m;
            C0911j c0911j = new C0911j("from", str2);
            C0911j c0911j2 = new C0911j("service", enumC12436d.name());
            C0911j c0911j3 = new C0911j("anilistId", new Integer(i9));
            C0911j c0911j4 = new C0911j("status", str);
            C0911j[] c0911jArr = new C0911j[4];
            c0911jArr[c6] = c0911j;
            c0911jArr[1] = c0911j2;
            c0911jArr[2] = c0911j3;
            c0911jArr[3] = c0911j4;
            this.f14611B.setValue(AbstractC3656a.m6793R(m1988a, enumC3170a, objArr, AbstractC1125G.m2226e0(c0911jArr)).m5556e(null));
            this.f14612C.setValue(null);
        }
        return c0900b;
    }
}
