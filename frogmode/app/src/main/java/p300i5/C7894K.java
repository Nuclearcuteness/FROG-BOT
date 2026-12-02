package p300i5;

import p039E4.C0812O;
import p041E6.C0900B;
import p125O4.C3389h0;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p320k5.C9181U7;
import p320k5.C9462y6;

/* renamed from: i5.K */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7894K implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f32630m;

    /* renamed from: n */
    public final /* synthetic */ Object f32631n;

    /* renamed from: o */
    public final /* synthetic */ Object f32632o;

    public /* synthetic */ C7894K(Object obj, int i8, Object obj2) {
        this.f32630m = i8;
        this.f32631n = obj;
        this.f32632o = obj2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String obj4;
        C0900B c0900b = C0900B.f3255a;
        Object obj5 = this.f32632o;
        Object obj6 = this.f32631n;
        String str3 = (String) obj;
        Long l8 = (Long) obj2;
        switch (this.f32630m) {
            case 0:
                long longValue = l8.longValue();
                long longValue2 = ((Long) obj3).longValue();
                AbstractC5444k.m9028h(str3, "streamUrl");
                C3389h0 c3389h0 = (C3389h0) ((InterfaceC5122Z) obj6).getValue();
                Double m12381w0 = (c3389h0 == null || (str2 = c3389h0.f12234c) == null || (obj4 = AbstractC7049p.m12333E1(str2).toString()) == null) ? null : AbstractC7055v.m12381w0(obj4);
                if (c3389h0 != null && m12381w0 != null && (str = (String) ((InterfaceC5122Z) obj5).getValue()) != null && str.equals(str3)) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1865v(c3389h0.f12232a, m12381w0.doubleValue(), longValue, longValue2);
                    break;
                }
                break;
            default:
                long longValue3 = l8.longValue();
                long longValue4 = ((Long) obj3).longValue();
                AbstractC5444k.m9028h(str3, "<unused var>");
                if (longValue4 > 0) {
                    C9462y6 c9462y6 = (C9462y6) obj5;
                    ((C9181U7) obj6).f38641c.m15212k(c9462y6.f39948b, c9462y6.f39949c, longValue3 / longValue4, false);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
