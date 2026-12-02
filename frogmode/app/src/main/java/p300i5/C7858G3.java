package p300i5;

import java.util.Map;
import java.util.Set;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0861w;
import p041E6.C0900B;
import p050F6.C1119A;
import p050F6.C1120B;
import p125O4.C3389h0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;

/* renamed from: i5.G3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7858G3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f32332m;

    /* renamed from: n */
    public final /* synthetic */ Object f32333n;

    /* renamed from: o */
    public final /* synthetic */ long f32334o;

    public /* synthetic */ C7858G3(Object obj, long j8, int i8) {
        this.f32332m = i8;
        this.f32333n = obj;
        this.f32334o = j8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C3389h0 c3389h0;
        Double m12381w0;
        C0861w m1844j;
        long j8 = this.f32334o;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f32333n;
        switch (this.f32332m) {
            case 0:
                ((InterfaceC5042c) obj).mo350c(Long.valueOf(j8 - 250));
                break;
            case 1:
                ((InterfaceC5042c) obj).mo350c(Long.valueOf(j8 + 250));
                break;
            default:
                C7827D2 c7827d2 = (C7827D2) obj;
                if (c7827d2 != null && (c3389h0 = c7827d2.f32078c) != null && (m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(c3389h0.f12234c).toString())) != null) {
                    double doubleValue = m12381w0.doubleValue();
                    C0812O c0812o = C0812O.f2913a;
                    C0799B m1853i = C0812O.m1853i(c3389h0.f12232a);
                    long j9 = this.f32334o;
                    long j10 = 0;
                    if (m1853i != null && (m1844j = AbstractC0802E.m1844j(m1853i, doubleValue)) != null) {
                        Long valueOf = Long.valueOf(m1844j.f3055b);
                        if (j9 <= 0) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            j10 = valueOf.longValue();
                        }
                    }
                    long j11 = j10;
                    Set set = m1853i != null ? m1853i.f2871k : null;
                    if (set == null) {
                        set = C1120B.f3914m;
                    }
                    Set set2 = set;
                    Map map = m1853i != null ? m1853i.f2873m : null;
                    if (map == null) {
                        map = C1119A.f3913m;
                    }
                    C0812O.m1867x(new C0799B(c3389h0.f12232a, c3389h0.f12233b, c3389h0.f12237f, doubleValue, c3389h0.f12235d, c3389h0.f12238g, c3389h0.f12239h, j9, j11, 0L, set2, map, 2560));
                    break;
                }
                break;
        }
        return c0900b;
    }
}
