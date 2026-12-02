package p329l5;

import com.anilili.data.model.StreamItem;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3252A1;
import p125O4.EnumC3464x1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;
import p320k5.C9025D3;
import p320k5.C9115N3;
import p320k5.C9186V3;
import p320k5.C9432v3;

/* renamed from: l5.S4 */
/* loaded from: classes3.dex */
public final class C9754S4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f41253A;

    /* renamed from: B */
    public final /* synthetic */ List f41254B;

    /* renamed from: C */
    public final /* synthetic */ C5130d0 f41255C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f41256D;

    /* renamed from: E */
    public final /* synthetic */ C5130d0 f41257E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f41258F;

    /* renamed from: q */
    public C9186V3 f41259q;

    /* renamed from: r */
    public InterfaceC5122Z f41260r;

    /* renamed from: s */
    public int f41261s;

    /* renamed from: t */
    public int f41262t;

    /* renamed from: u */
    public final /* synthetic */ C9186V3 f41263u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41264v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f41265w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f41266x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f41267y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f41268z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9754S4(C9186V3 c9186v3, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, List list, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41263u = c9186v3;
        this.f41264v = interfaceC5122Z;
        this.f41265w = c5130d0;
        this.f41266x = interfaceC5122Z2;
        this.f41267y = interfaceC5122Z3;
        this.f41268z = interfaceC5122Z4;
        this.f41253A = interfaceC5122Z5;
        this.f41254B = list;
        this.f41255C = c5130d02;
        this.f41256D = interfaceC5122Z6;
        this.f41257E = c5130d03;
        this.f41258F = interfaceC5122Z7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9754S4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9754S4(this.f41263u, this.f41264v, this.f41265w, this.f41266x, this.f41267y, this.f41268z, this.f41253A, this.f41254B, this.f41255C, this.f41256D, this.f41257E, this.f41258F, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009f  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int m8389f;
        C9186V3 c9186v3;
        String str;
        Object m13216H;
        InterfaceC5122Z interfaceC5122Z;
        int i8;
        C9186V3 c9186v32;
        Exception e3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f41262t;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f41268z;
        InterfaceC5122Z interfaceC5122Z3 = this.f41264v;
        InterfaceC5122Z interfaceC5122Z4 = this.f41266x;
        try {
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                Set set = AbstractC9790W4.f41535a;
                if (((Long) interfaceC5122Z3.getValue()) == null) {
                    m8389f = this.f41265w.m8389f();
                    InterfaceC5122Z interfaceC5122Z5 = this.f41267y;
                    c9186v3 = this.f41263u;
                    if (c9186v3 == null) {
                        AbstractC9790W4.m15978c(interfaceC5122Z4, false);
                        interfaceC5122Z5.setValue(null);
                        return c0900b;
                    }
                    interfaceC5122Z5.setValue(null);
                    Boolean bool = Boolean.FALSE;
                    interfaceC5122Z2.setValue(bool);
                    this.f41253A.setValue(bool);
                    String str2 = c9186v3.f38682h;
                    if (!AbstractC7056w.m12384B0(str2, "native-live-resolver", true)) {
                        AbstractC9790W4.m15978c(interfaceC5122Z4, false);
                        EnumC3464x1 m5761a = AbstractC3252A1.m5761a(str2, c9186v3.f38678d);
                        if (m5761a != null) {
                            str = m5761a.f12528m;
                        } else {
                            if (AbstractC7049p.m12354c1(str2)) {
                                str2 = "hls";
                            }
                            str = str2;
                        }
                        C1329g c1329g = new C1329g();
                        String str3 = c9186v3.f38680f;
                        if (!AbstractC7049p.m12354c1(str3)) {
                            c1329g.put("User-Agent", str3);
                        }
                        String str4 = c9186v3.f38679e;
                        if (!AbstractC7049p.m12354c1(str4)) {
                            c1329g.put("Referer", str4);
                        }
                        C1329g m2804c = c1329g.m2804c();
                        String str5 = c9186v3.f38684j;
                        interfaceC5122Z5.setValue(new StreamItem(c9186v3.f38678d, str, c9186v3.f38681g, !AbstractC7049p.m12354c1(str5) ? str5 : null, AbstractC7049p.m12354c1(str4) ? null : str4, true, null, null, null, m2804c, !str.equalsIgnoreCase("embed"), 0L, null, null, 14592, null));
                        return c0900b;
                    }
                    AbstractC9790W4.m15978c(interfaceC5122Z4, true);
                    try {
                        C9115N3 c9115n3 = C9115N3.f38260a;
                        this.f41259q = c9186v3;
                        this.f41260r = interfaceC5122Z5;
                        this.f41261s = m8389f;
                        this.f41262t = 1;
                        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9025D3(c9186v3, null), this);
                        if (m13216H == enumC2975a) {
                            return enumC2975a;
                        }
                        interfaceC5122Z = interfaceC5122Z5;
                    } catch (Exception e8) {
                        e3 = e8;
                        i8 = m8389f;
                        c9186v32 = c9186v3;
                        AbstractC9790W4.m15978c(interfaceC5122Z4, false);
                        if (!(e3 instanceof C9432v3)) {
                            AbstractC9300h2.m15450a("live", c9186v32.f38676b, AbstractC9300h2.m15451b(e3));
                        }
                        AbstractC9790W4.m15980e(this.f41254B, this.f41255C, this.f41265w, interfaceC5122Z3, interfaceC5122Z2, this.f41253A, this.f41256D, this.f41267y, this.f41257E, this.f41258F, "No playable live feed responded.", c9186v32.f38675a, i8, e3, false, 0L, 49152);
                        return c0900b;
                    }
                }
                return c0900b;
            }
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m8389f = this.f41261s;
            interfaceC5122Z = this.f41260r;
            c9186v32 = this.f41259q;
            try {
                AbstractC4759u.m7881Y(obj);
                c9186v3 = c9186v32;
                m13216H = obj;
            } catch (Exception e9) {
                e3 = e9;
                i8 = m8389f;
                AbstractC9790W4.m15978c(interfaceC5122Z4, false);
                if (!(e3 instanceof C9432v3)) {
                }
                AbstractC9790W4.m15980e(this.f41254B, this.f41255C, this.f41265w, interfaceC5122Z3, interfaceC5122Z2, this.f41253A, this.f41256D, this.f41267y, this.f41257E, this.f41258F, "No playable live feed responded.", c9186v32.f38675a, i8, e3, false, 0L, 49152);
                return c0900b;
            }
            Set set2 = AbstractC9790W4.f41535a;
            interfaceC5122Z.setValue((StreamItem) m13216H);
            AbstractC9790W4.m15978c(interfaceC5122Z4, false);
            return c0900b;
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
