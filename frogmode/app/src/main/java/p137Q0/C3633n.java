package p137Q0;

import android.text.Layout;
import java.io.Serializable;
import p009B0.C0307x;
import p041E6.C0900B;
import p062H0.C1353I;
import p113N0.C3161i;
import p129P.AbstractC3489c;
import p146R0.C3721A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p195W6.C5455v;
import p195W6.C5457x;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p359p0.C10532h;
import p359p0.C10539o;
import p377r0.C10740b;

/* renamed from: Q0.n */
/* loaded from: classes3.dex */
public final class C3633n extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f13165n = 0;

    /* renamed from: o */
    public final /* synthetic */ long f13166o;

    /* renamed from: p */
    public final /* synthetic */ Object f13167p;

    /* renamed from: q */
    public final /* synthetic */ Serializable f13168q;

    /* renamed from: r */
    public final /* synthetic */ Object f13169r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3633n(long j8, float[] fArr, C5455v c5455v, C5454u c5454u) {
        super(1);
        this.f13166o = j8;
        this.f13167p = fArr;
        this.f13168q = c5455v;
        this.f13169r = c5454u;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3620a c3620a;
        long j8;
        boolean z8;
        float m5536a;
        float m5536a2;
        float f8;
        switch (this.f13165n) {
            case 0:
                C3637r c3637r = (C3637r) obj;
                int i8 = c3637r.f13186b;
                long j9 = this.f13166o;
                int m6720e = i8 > C3616L.m6720e(j9) ? c3637r.f13186b : C3616L.m6720e(j9);
                int m6719d = C3616L.m6719d(j9);
                int i9 = c3637r.f13187c;
                if (i9 >= m6719d) {
                    i9 = C3616L.m6719d(j9);
                }
                long m6471m = AbstractC3489c.m6471m(c3637r.m6769b(m6720e), c3637r.m6769b(i9));
                C5455v c5455v = (C5455v) this.f13168q;
                int i10 = c5455v.f22111m;
                C3620a c3620a2 = c3637r.f13185a;
                int m6720e2 = C3616L.m6720e(m6471m);
                int m6719d2 = C3616L.m6719d(m6471m);
                C3721A c3721a = c3620a2.f13131d;
                Layout layout = c3721a.f13506e;
                int length = layout.getText().length();
                if (m6720e2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0");
                }
                if (m6720e2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length");
                }
                if (m6719d2 <= m6720e2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset");
                }
                if (m6719d2 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
                }
                int i11 = (m6719d2 - m6720e2) * 4;
                float[] fArr = (float[]) this.f13167p;
                if (fArr.length - i10 < i11) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(m6720e2);
                int lineForOffset2 = layout.getLineForOffset(m6719d2 - 1);
                C3161i c3161i = new C3161i(c3721a);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int m6886f = c3721a.m6886f(lineForOffset);
                        int max = Math.max(m6720e2, lineStart);
                        int min = Math.min(m6719d2, m6886f);
                        float m6887g = c3721a.m6887g(lineForOffset);
                        float m6885e = c3721a.m6885e(lineForOffset);
                        c3620a = c3620a2;
                        j8 = m6471m;
                        boolean z9 = false;
                        boolean z10 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (max < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(max);
                            if (!z10 || isRtlCharAt) {
                                if (z10 && isRtlCharAt) {
                                    z9 = false;
                                    float m5536a3 = c3161i.m5536a(max, false, false, false);
                                    z8 = z10;
                                    m5536a = c3161i.m5536a(max + 1, true, true, false);
                                    m5536a2 = m5536a3;
                                } else {
                                    z8 = z10;
                                    z9 = false;
                                    if (z8 || !isRtlCharAt) {
                                        m5536a = c3161i.m5536a(max, false, false, false);
                                        m5536a2 = c3161i.m5536a(max + 1, true, true, false);
                                    } else {
                                        m5536a2 = c3161i.m5536a(max, false, false, true);
                                        m5536a = c3161i.m5536a(max + 1, true, true, true);
                                    }
                                }
                                fArr[i10] = m5536a;
                                fArr[i10 + 1] = m6887g;
                                fArr[i10 + 2] = m5536a2;
                                fArr[i10 + 3] = m6885e;
                                i10 += 4;
                                max++;
                                z10 = z8;
                            } else {
                                m5536a = c3161i.m5536a(max, z9, z9, true);
                                z8 = z10;
                                m5536a2 = c3161i.m5536a(max + 1, true, true, true);
                            }
                            z9 = false;
                            fArr[i10] = m5536a;
                            fArr[i10 + 1] = m6887g;
                            fArr[i10 + 2] = m5536a2;
                            fArr[i10 + 3] = m6885e;
                            i10 += 4;
                            max++;
                            z10 = z8;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            c3620a2 = c3620a;
                            m6471m = j8;
                        }
                    }
                } else {
                    c3620a = c3620a2;
                    j8 = m6471m;
                }
                int m6718c = (C3616L.m6718c(j8) * 4) + c5455v.f22111m;
                int i12 = c5455v.f22111m;
                while (true) {
                    C5454u c5454u = (C5454u) this.f13169r;
                    if (i12 >= m6718c) {
                        c5455v.f22111m = m6718c;
                        c5454u.f22110m = c3620a.m6731b() + c5454u.f22110m;
                        return C0900B.f3255a;
                    }
                    int i13 = i12 + 1;
                    float f9 = fArr[i13];
                    float f10 = c5454u.f22110m;
                    fArr[i13] = f9 + f10;
                    int i14 = i12 + 3;
                    fArr[i14] = fArr[i14] + f10;
                    i12 += 4;
                }
            default:
                C1353I c1353i = (C1353I) obj;
                c1353i.m2900a();
                C10334d c10334d = (C10334d) this.f13167p;
                C5457x c5457x = (C5457x) this.f13168q;
                long j10 = this.f13166o;
                C10539o c10539o = (C10539o) this.f13169r;
                C10740b c10740b = c1353i.f4678m;
                C0307x c0307x = (C0307x) c10740b.f45701n.f26214n;
                float f11 = c10334d.f44135a;
                float f12 = c10334d.f44136b;
                c0307x.m724P(f11, f12);
                try {
                    f8 = f12;
                } catch (Throwable th) {
                    th = th;
                    f8 = f12;
                }
                try {
                    AbstractC10303E.m16452f(c1353i, (C10532h) c5457x.f22113m, j10, 0L, 0L, 0.0f, c10539o, 0, 890);
                    ((C0307x) c10740b.f45701n.f26214n).m724P(-f11, -f8);
                    return C0900B.f3255a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C0307x) c10740b.f45701n.f26214n).m724P(-f11, -f8);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3633n(C10334d c10334d, C5457x c5457x, long j8, C10539o c10539o) {
        super(1);
        this.f13167p = c10334d;
        this.f13168q = c5457x;
        this.f13166o = j8;
        this.f13169r = c10539o;
    }
}
