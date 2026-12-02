package p391s6;

import java.util.Arrays;
import org.chromium.net.UrlRequest;
import p112N.C3139m;
import p191W2.C5228g;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: s6.b */
/* loaded from: classes3.dex */
public final class C10891b {

    /* renamed from: b */
    public static final int[] f46299b = {0, 9, 11, 1114111};

    /* renamed from: c */
    public static final int[] f46300c = {0, 1114111};

    /* renamed from: a */
    public Object f46301a;

    /* renamed from: a */
    public C5228g m17559a(int i8) {
        C5228g m17564f = m17564f(3);
        int i9 = m17564f.f21065a;
        m17564f.f21066b = i9 << 1;
        C3139m c3139m = (C3139m) this.f46301a;
        ((C10892c[]) c3139m.f11244e)[i9].f46304c = i8;
        int i10 = i8 + 1;
        if (c3139m.f11243d < i10) {
            c3139m.f11243d = i10;
        }
        return m17564f;
    }

    /* renamed from: b */
    public C5228g m17560b(C5228g c5228g, C5228g c5228g2) {
        int i8;
        boolean z8 = false;
        int i9 = c5228g.f21065a;
        if (i9 == 0 || (i8 = c5228g2.f21065a) == 0) {
            return new C5228g(0, 0, false);
        }
        ((C3139m) this.f46301a).m5533e(c5228g.f21066b, i8);
        int i10 = c5228g2.f21066b;
        if (c5228g.f21067c && c5228g2.f21067c) {
            z8 = true;
        }
        return new C5228g(i9, i10, z8);
    }

    /* renamed from: c */
    public C5228g m17561c(C10898i c10898i) {
        int i8;
        int m18602c = AbstractC11375i.m18602c(c10898i.f46336a);
        C3139m c3139m = (C3139m) this.f46301a;
        C5228g c5228g = null;
        switch (m18602c) {
            case 0:
                return new C5228g(0, 0, false);
            case 1:
                return m17565g();
            case 2:
                int[] iArr = c10898i.f46339d;
                if (iArr.length == 0) {
                    return m17565g();
                }
                for (int i9 : iArr) {
                    C5228g m17566h = m17566h(new int[]{i9}, c10898i.f46337b);
                    c5228g = c5228g == null ? m17566h : m17560b(c5228g, m17566h);
                }
                return c5228g;
            case 3:
                return m17566h(c10898i.f46339d, c10898i.f46337b);
            case 4:
                return m17566h(f46299b, 0);
            case 5:
                return m17566h(f46300c, 0);
            case 6:
                return m17562d(1);
            case 7:
                return m17562d(2);
            case 8:
                return m17562d(4);
            case 9:
                return m17562d(8);
            case 10:
                return m17562d(16);
            case 11:
                return m17562d(32);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return m17560b(m17560b(m17559a(c10898i.f46342g << 1), m17561c(c10898i.f46338c[0])), m17559a((c10898i.f46342g << 1) | 1));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5228g m17561c = m17561c(c10898i.f46338c[0]);
                boolean z8 = (c10898i.f46337b & 32) != 0;
                if (!m17561c.f21067c) {
                    return m17563e(m17561c, z8);
                }
                int i10 = m17563e(m17561c, z8).f21066b;
                C5228g m17564f = m17564f(1);
                C10892c[] c10892cArr = (C10892c[]) c3139m.f11244e;
                int i11 = m17564f.f21065a;
                C10892c c10892c = c10892cArr[i11];
                int i12 = m17561c.f21065a;
                if (z8) {
                    c10892c.f46304c = i12;
                    m17564f.f21066b = i11 << 1;
                } else {
                    c10892c.f46303b = i12;
                    m17564f.f21066b = (i11 << 1) | 1;
                }
                m17564f.f21066b = c3139m.m5530b(m17564f.f21066b, i10);
                return m17564f;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5228g m17561c2 = m17561c(c10898i.f46338c[0]);
                return new C5228g(m17561c2.f21065a, m17563e(m17561c2, (c10898i.f46337b & 32) != 0).f21066b, m17561c2.f21067c);
            case AbstractC12295c.f51960e /* 15 */:
                C5228g m17561c3 = m17561c(c10898i.f46338c[0]);
                boolean z9 = (c10898i.f46337b & 32) != 0;
                C5228g m17564f2 = m17564f(1);
                C3139m c3139m2 = (C3139m) this.f46301a;
                C10892c[] c10892cArr2 = (C10892c[]) c3139m2.f11244e;
                int i13 = m17564f2.f21065a;
                C10892c c10892c2 = c10892cArr2[i13];
                if (z9) {
                    c10892c2.f46304c = m17561c3.f21065a;
                    m17564f2.f21066b = i13 << 1;
                } else {
                    c10892c2.f46303b = m17561c3.f21065a;
                    m17564f2.f21066b = 1 | (i13 << 1);
                }
                m17564f2.f21066b = c3139m2.m5530b(m17564f2.f21066b, m17561c3.f21066b);
                return m17564f2;
            case 16:
            default:
                throw new IllegalStateException("regexp: unhandled case in compile");
            case 17:
                C10898i[] c10898iArr = c10898i.f46338c;
                if (c10898iArr.length == 0) {
                    return m17565g();
                }
                for (C10898i c10898i2 : c10898iArr) {
                    C5228g m17561c4 = m17561c(c10898i2);
                    if (c5228g != null) {
                        m17561c4 = m17560b(c5228g, m17561c4);
                    }
                    c5228g = m17561c4;
                }
                return c5228g;
            case 18:
                C10898i[] c10898iArr2 = c10898i.f46338c;
                if (c10898iArr2.length == 0) {
                    return m17565g();
                }
                for (C10898i c10898i3 : c10898iArr2) {
                    C5228g m17561c5 = m17561c(c10898i3);
                    if (c5228g == null || (i8 = c5228g.f21065a) == 0) {
                        c5228g = m17561c5;
                    } else if (m17561c5.f21065a != 0) {
                        C5228g m17564f3 = m17564f(1);
                        C10892c c10892c3 = ((C10892c[]) c3139m.f11244e)[m17564f3.f21065a];
                        c10892c3.f46303b = i8;
                        c10892c3.f46304c = m17561c5.f21065a;
                        m17564f3.f21066b = c3139m.m5530b(c5228g.f21066b, m17561c5.f21066b);
                        m17564f3.f21067c = c5228g.f21067c || m17561c5.f21067c;
                        c5228g = m17564f3;
                    }
                }
                return c5228g;
        }
    }

    /* renamed from: d */
    public C5228g m17562d(int i8) {
        C5228g m17564f = m17564f(4);
        C10892c[] c10892cArr = (C10892c[]) ((C3139m) this.f46301a).f11244e;
        int i9 = m17564f.f21065a;
        c10892cArr[i9].f46304c = i8;
        m17564f.f21066b = i9 << 1;
        return m17564f;
    }

    /* renamed from: e */
    public C5228g m17563e(C5228g c5228g, boolean z8) {
        C5228g m17564f = m17564f(1);
        C3139m c3139m = (C3139m) this.f46301a;
        C10892c[] c10892cArr = (C10892c[]) c3139m.f11244e;
        int i8 = m17564f.f21065a;
        C10892c c10892c = c10892cArr[i8];
        if (z8) {
            c10892c.f46304c = c5228g.f21065a;
            m17564f.f21066b = i8 << 1;
        } else {
            c10892c.f46303b = c5228g.f21065a;
            m17564f.f21066b = (i8 << 1) | 1;
        }
        c3139m.m5533e(c5228g.f21066b, i8);
        return m17564f;
    }

    /* renamed from: f */
    public C5228g m17564f(int i8) {
        C3139m c3139m = (C3139m) this.f46301a;
        int i9 = c3139m.f11241b;
        C10892c[] c10892cArr = (C10892c[]) c3139m.f11244e;
        if (i9 >= c10892cArr.length) {
            c3139m.f11244e = (C10892c[]) Arrays.copyOf(c10892cArr, c10892cArr.length * 2);
        }
        C10892c[] c10892cArr2 = (C10892c[]) c3139m.f11244e;
        int i10 = c3139m.f11241b;
        C10892c c10892c = new C10892c();
        c10892c.f46302a = i8;
        c10892cArr2[i10] = c10892c;
        c3139m.f11241b = i10 + 1;
        return new C5228g(i10, 0, true);
    }

    /* renamed from: g */
    public C5228g m17565g() {
        C5228g m17564f = m17564f(7);
        m17564f.f21066b = m17564f.f21065a << 1;
        return m17564f;
    }

    /* renamed from: h */
    public C5228g m17566h(int[] iArr, int i8) {
        C5228g m17564f = m17564f(8);
        m17564f.f21067c = false;
        C10892c[] c10892cArr = (C10892c[]) ((C3139m) this.f46301a).f11244e;
        int i9 = m17564f.f21065a;
        C10892c c10892c = c10892cArr[i9];
        c10892c.f46305d = iArr;
        int i10 = i8 & 1;
        if (iArr.length != 1 || AbstractC10900k.m17730f(iArr[0]) == iArr[0]) {
            i10 = 0;
        }
        c10892c.f46304c = i10;
        m17564f.f21066b = i9 << 1;
        if (((i10 & 1) == 0 && iArr.length == 1) || (iArr.length == 2 && iArr[0] == iArr[1])) {
            c10892c.f46302a = 9;
            return m17564f;
        }
        if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
            c10892c.f46302a = 10;
            return m17564f;
        }
        if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
            c10892c.f46302a = 11;
        }
        return m17564f;
    }
}
