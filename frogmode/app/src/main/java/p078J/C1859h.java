package p078J;

import java.util.List;
import p041E6.C0900B;
import p112N.C3114K;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p186V6.InterfaceC5042c;
import p189W0.C5194h;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;
import p432y.EnumC11999d0;

/* renamed from: J.h */
/* loaded from: classes3.dex */
public final class C1859h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C1859h f6630o = new C1859h(1, 0);

    /* renamed from: p */
    public static final C1859h f6631p = new C1859h(1, 1);

    /* renamed from: q */
    public static final C1859h f6632q = new C1859h(1, 2);

    /* renamed from: r */
    public static final C1859h f6633r = new C1859h(1, 3);

    /* renamed from: s */
    public static final C1859h f6634s = new C1859h(1, 4);

    /* renamed from: t */
    public static final C1859h f6635t = new C1859h(1, 5);

    /* renamed from: u */
    public static final C1859h f6636u = new C1859h(1, 6);

    /* renamed from: v */
    public static final C1859h f6637v = new C1859h(1, 7);

    /* renamed from: w */
    public static final C1859h f6638w = new C1859h(1, 8);

    /* renamed from: x */
    public static final C1859h f6639x = new C1859h(1, 9);

    /* renamed from: y */
    public static final C1859h f6640y = new C1859h(1, 10);

    /* renamed from: n */
    public final /* synthetic */ int f6641n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1859h(int i8, int i9) {
        super(i8);
        this.f6641n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Integer num;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f6641n) {
            case 0:
                return c0900b;
            case 1:
                return c0900b;
            case 2:
                return c0900b;
            case 3:
                C3114K c3114k = (C3114K) obj;
                long j8 = c3114k.f11152f;
                int i8 = C3616L.f13120c;
                return new C5194h(((int) (j8 & 4294967295L)) - AbstractC1852d0.m3910m((int) (4294967295L & j8), c3114k.f11153g.f13147m), 0);
            case 4:
                C3114K c3114k2 = (C3114K) obj;
                String str = c3114k2.f11153g.f13147m;
                long j9 = c3114k2.f11152f;
                int i9 = C3616L.f13120c;
                int m3907j = AbstractC1852d0.m3907j((int) (j9 & 4294967295L), str);
                if (m3907j != -1) {
                    return new C5194h(0, m3907j - ((int) (4294967295L & c3114k2.f11152f)));
                }
                return null;
            case 5:
                C3114K c3114k3 = (C3114K) obj;
                Integer m5493d = c3114k3.m5493d();
                if (m5493d == null) {
                    return null;
                }
                int intValue = m5493d.intValue();
                long j10 = c3114k3.f11152f;
                int i10 = C3616L.f13120c;
                return new C5194h(((int) (4294967295L & j10)) - intValue, 0);
            case 6:
                C3114K c3114k4 = (C3114K) obj;
                Integer m5492c = c3114k4.m5492c();
                if (m5492c == null) {
                    return null;
                }
                int intValue2 = m5492c.intValue();
                long j11 = c3114k4.f11152f;
                int i11 = C3616L.f13120c;
                return new C5194h(0, intValue2 - ((int) (4294967295L & j11)));
            case 7:
                C3114K c3114k5 = (C3114K) obj;
                C3613I c3613i = c3114k5.f11149c;
                if (c3613i != null) {
                    int m6720e = C3616L.m6720e(c3114k5.f11152f);
                    InterfaceC5207u interfaceC5207u = c3114k5.f11150d;
                    num = Integer.valueOf(interfaceC5207u.mo3885d(c3613i.m6706i(c3613i.m6703f(interfaceC5207u.mo3886e(m6720e)))));
                } else {
                    num = null;
                }
                if (num == null) {
                    return null;
                }
                int intValue3 = num.intValue();
                long j12 = c3114k5.f11152f;
                int i12 = C3616L.f13120c;
                return new C5194h(((int) (4294967295L & j12)) - intValue3, 0);
            case 8:
                C3114K c3114k6 = (C3114K) obj;
                Integer m5491b = c3114k6.m5491b();
                if (m5491b == null) {
                    return null;
                }
                int intValue4 = m5491b.intValue();
                long j13 = c3114k6.f11152f;
                int i13 = C3616L.f13120c;
                return new C5194h(0, intValue4 - ((int) (4294967295L & j13)));
            case 9:
                List list = (List) obj;
                Object obj2 = list.get(1);
                AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                EnumC11999d0 enumC11999d0 = ((Boolean) obj2).booleanValue() ? EnumC11999d0.f50656m : EnumC11999d0.f50657n;
                Object obj3 = list.get(0);
                AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C1821N0(enumC11999d0, ((Float) obj3).floatValue());
            default:
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                ((C3223k) obj).m5610h(C3231s.f11668m, c0900b);
                return c0900b;
        }
    }
}
