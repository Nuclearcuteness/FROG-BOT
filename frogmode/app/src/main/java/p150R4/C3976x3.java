package p150R4;

import android.content.Context;
import android.widget.Toast;
import java.util.Iterator;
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
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.x3 */
/* loaded from: classes3.dex */
public final class C3976x3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14631q;

    /* renamed from: r */
    public /* synthetic */ Object f14632r;

    /* renamed from: s */
    public final /* synthetic */ int f14633s;

    /* renamed from: t */
    public final /* synthetic */ boolean f14634t;

    /* renamed from: u */
    public final /* synthetic */ Integer f14635u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f14636v;

    /* renamed from: w */
    public final /* synthetic */ Context f14637w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f14638x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3976x3(int i8, boolean z8, Integer num, EnumC12436d enumC12436d, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14633s = i8;
        this.f14634t = z8;
        this.f14635u = num;
        this.f14636v = enumC12436d;
        this.f14637w = context;
        this.f14638x = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3976x3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3976x3 c3976x3 = new C3976x3(this.f14633s, this.f14634t, this.f14635u, this.f14636v, this.f14637w, this.f14638x, interfaceC2717d);
        c3976x3.f14632r = obj;
        return c3976x3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14631q;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f14634t;
        int i9 = this.f14633s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Integer num = this.f14635u;
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f14631q = 1;
                if (c12221l1.m19419X(i9, z8, num, this) == enumC2975a) {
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
        boolean z9 = m7903z instanceof C0913l;
        EnumC12436d enumC12436d = this.f14636v;
        String str = enumC12436d.f52431m;
        if (!z9) {
            String str2 = z8 ? "COMPLETED" : "CURRENT";
            C0812O c0812o = C0812O.f2913a;
            C0812O.m1866w(i9, str2);
            if (z8) {
                C0812O.m1861r(i9, true);
            }
            if (!str2.equals("PLANNING")) {
                Iterator it = ((Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (((C0854p0) obj2).f3045a == i9) {
                        break;
                    }
                }
                C0854p0 c0854p0 = (C0854p0) obj2;
                if (c0854p0 != null) {
                    C0812O c0812o2 = C0812O.f2913a;
                    C0812O.m1864u(c0854p0);
                }
            }
            C0812O.f2913a.m1868q(true);
            C3057n0 c3057n0 = C3057n0.f11008a;
            StringBuilder m8450u = AbstractC5147m.m8450u("Detail watched toggle confirmed service=", i9, str, " id=", " watched=");
            m8450u.append(z8);
            c3057n0.m5415e(m8450u.toString());
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0 c3057n02 = C3057n0.f11008a;
            StringBuilder m8450u2 = AbstractC5147m.m8450u("Detail watched toggle failed service=", i9, str, " id=", " watched=");
            m8450u2.append(z8);
            c3057n02.m5419t(m8450u2.toString(), m1988a);
            Toast.makeText(this.f14637w, AbstractC3656a.m6793R(m1988a, EnumC3170a.f11439x0, new Object[]{str}, AbstractC1125G.m2226e0(new C0911j("from", "watched_toggle"), new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i9)), new C0911j("watched", Boolean.valueOf(z8)))).m5556e(null), 1).show();
        }
        this.f14638x.setValue(Boolean.FALSE);
        return c0900b;
    }
}
