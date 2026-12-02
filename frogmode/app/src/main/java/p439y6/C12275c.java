package p439y6;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.HashMap;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p358p.C10463l;
import p422w6.C11835b;
import p430x6.C11900b;
import p448z6.C12466a;

/* renamed from: y6.c */
/* loaded from: classes3.dex */
public final class C12275c extends AbstractC12273a {

    /* renamed from: k */
    public static final double[] f51862k = {0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d};

    /* renamed from: l */
    public static final double[] f51863l = {18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d};

    /* renamed from: m */
    public static final double[] f51864m = {35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C12275c(C11835b c11835b, double d8, int i8) {
        super(c11835b, r2, d8, r5, AbstractC8970b.m15034s(AbstractC8970b.m15041z(c11835b, r0, f51863l), 24.0d), AbstractC8970b.m15034s(AbstractC8970b.m15041z(c11835b, r0, f51864m), 32.0d), AbstractC8970b.m15034s(r3, 10.0d), AbstractC8970b.m15034s(r3, 12.0d));
        C11900b c11900b;
        switch (i8) {
            case 1:
                EnumC12276d enumC12276d = EnumC12276d.f51869q;
                double d9 = c11835b.f50116b;
                double d10 = c11835b.f50117c;
                C11900b m15034s = AbstractC8970b.m15034s(d9, d10);
                C11900b m15034s2 = AbstractC8970b.m15034s(d9, Math.max(d10 - 32.0d, d10 * 0.5d));
                C12466a c12466a = new C12466a(c11835b);
                C11835b c11835b2 = c12466a.f52504b;
                if (c11835b2 != null) {
                    c11900b = m15034s2;
                } else {
                    double d11 = c12466a.m19699a().f50116b;
                    Object obj = ((HashMap) c12466a.m19702d()).get(c12466a.m19699a());
                    AbstractC5444k.m9025e(obj);
                    double doubleValue = ((Number) obj).doubleValue();
                    double d12 = c12466a.m19703e().f50116b;
                    Object obj2 = ((HashMap) c12466a.m19702d()).get(c12466a.m19703e());
                    AbstractC5444k.m9025e(obj2);
                    double doubleValue2 = ((Number) obj2).doubleValue() - doubleValue;
                    boolean m16760K = C10463l.m16760K(c11835b.f50116b, d11, d12);
                    double d13 = m16760K ? d12 : d11;
                    double d14 = m16760K ? d11 : d12;
                    C11835b c11835b3 = (C11835b) ((ArrayList) c12466a.m19700b()).get((int) Math.rint(d9));
                    Object obj3 = ((HashMap) c12466a.m19702d()).get(c12466a.m19703e());
                    AbstractC5444k.m9025e(obj3);
                    double doubleValue3 = ((Number) obj3).doubleValue();
                    Object obj4 = ((HashMap) c12466a.m19702d()).get(c12466a.m19699a());
                    AbstractC5444k.m9025e(obj4);
                    double doubleValue4 = doubleValue3 - ((Number) obj4).doubleValue();
                    Object obj5 = ((HashMap) c12466a.m19702d()).get(c11835b);
                    AbstractC5444k.m9025e(obj5);
                    double doubleValue5 = ((Number) obj5).doubleValue();
                    c11900b = m15034s2;
                    Object obj6 = ((HashMap) c12466a.m19702d()).get(c12466a.m19699a());
                    AbstractC5444k.m9025e(obj6);
                    double doubleValue6 = doubleValue5 - ((Number) obj6).doubleValue();
                    double d15 = 0.0d;
                    double d16 = 1.0d - (doubleValue4 == 0.0d ? 0.5d : doubleValue6 / doubleValue4);
                    double d17 = 1000.0d;
                    double d18 = 0.0d;
                    while (d18 <= 360.0d) {
                        double d19 = ((1.0d * d18) + d13) % 360.0d;
                        double d20 = d19 < d15 ? d19 + 360.0d : d19;
                        if (C10463l.m16760K(d20, d13, d14)) {
                            C11835b c11835b4 = (C11835b) ((ArrayList) c12466a.m19700b()).get((int) Math.rint(d20));
                            Object obj7 = ((HashMap) c12466a.m19702d()).get(c11835b4);
                            AbstractC5444k.m9025e(obj7);
                            double abs = Math.abs(d16 - ((((Number) obj7).doubleValue() - doubleValue) / doubleValue2));
                            if (abs < d17) {
                                c11835b3 = c11835b4;
                                d17 = abs;
                            }
                            d18 += 1.0d;
                            d15 = 0.0d;
                        } else {
                            d18 += 1.0d;
                        }
                    }
                    c12466a.f52504b = c11835b3;
                    AbstractC5444k.m9025e(c11835b3);
                    c11835b2 = c11835b3;
                }
                C11835b m11944M = AbstractC6689e.m11944M(c11835b2);
                double d21 = d10 / 8.0d;
                super(c11835b, enumC12276d, d8, m15034s, c11900b, new C11900b(m11944M.f50116b, m11944M.f50117c, m11944M), AbstractC8970b.m15034s(d9, d21), AbstractC8970b.m15034s(d9, d21 + 4.0d));
                break;
            case 2:
                EnumC12276d enumC12276d2 = EnumC12276d.f51866n;
                double d22 = c11835b.f50116b;
                super(c11835b, enumC12276d2, d8, AbstractC8970b.m15034s(d22, 12.0d), AbstractC8970b.m15034s(d22, 8.0d), AbstractC8970b.m15034s(d22, 16.0d), AbstractC8970b.m15034s(d22, 2.0d), AbstractC8970b.m15034s(d22, 2.0d));
                break;
            case 3:
                EnumC12276d enumC12276d3 = EnumC12276d.f51867o;
                double d23 = c11835b.f50116b;
                double d24 = (60.0d + d23) % 360.0d;
                super(c11835b, enumC12276d3, d8, AbstractC8970b.m15034s(d23, 36.0d), AbstractC8970b.m15034s(d23, 16.0d), AbstractC8970b.m15034s(d24 < 0.0d ? d24 + 360.0d : d24, 24.0d), AbstractC8970b.m15034s(d23, 6.0d), AbstractC8970b.m15034s(d23, 8.0d));
                break;
            default:
                EnumC12276d enumC12276d4 = EnumC12276d.f51868p;
                double d25 = c11835b.f50116b;
                C11900b m15034s3 = AbstractC8970b.m15034s(d25, 200.0d);
                double[] dArr = f51862k;
                break;
        }
    }
}
