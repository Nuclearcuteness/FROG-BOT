package p137Q0;

import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import p003A2.C0061c;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p129P.AbstractC3489c;
import p146R0.C3721A;
import p176U5.AbstractC4802a;
import p195W6.C5454u;
import p195W6.C5455v;
import p207Y0.C5712c;
import p235b1.C6308j;
import p244c1.C6446a;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.C10519a0;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;

/* renamed from: Q0.o */
/* loaded from: classes.dex */
public final class C3634o {

    /* renamed from: a */
    public final C3636q f13170a;

    /* renamed from: b */
    public final int f13171b;

    /* renamed from: c */
    public final boolean f13172c;

    /* renamed from: d */
    public final float f13173d;

    /* renamed from: e */
    public final float f13174e;

    /* renamed from: f */
    public final int f13175f;

    /* renamed from: g */
    public final ArrayList f13176g;

    /* renamed from: h */
    public final ArrayList f13177h;

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public C3634o(C3636q c3636q, long j8, int i8, boolean z8) {
        boolean z9;
        int m11060g;
        this.f13170a = c3636q;
        this.f13171b = i8;
        if (C6446a.m11063j(j8) != 0 || C6446a.m11062i(j8) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) c3636q.f13184e;
        int size = arrayList2.size();
        int i9 = 0;
        int i10 = 0;
        float f8 = 0.0f;
        while (i9 < size) {
            C3638s c3638s = (C3638s) arrayList2.get(i9);
            C5712c c5712c = c3638s.f13192a;
            int m11061h = C6446a.m11061h(j8);
            if (C6446a.m11056c(j8)) {
                m11060g = C6446a.m11060g(j8) - ((int) Math.ceil(f8));
                if (m11060g < 0) {
                    m11060g = 0;
                }
            } else {
                m11060g = C6446a.m11060g(j8);
            }
            C3620a c3620a = new C3620a(c5712c, this.f13171b - i10, z8, AbstractC3489c.m6451c(0, m11061h, m11060g, 5));
            float m6731b = c3620a.m6731b() + f8;
            C3721A c3721a = c3620a.f13131d;
            int i11 = i10 + c3721a.f13507f;
            arrayList.add(new C3637r(c3620a, c3638s.f13193b, c3638s.f13194c, i10, i11, f8, m6731b));
            if (c3721a.f13504c || (i11 == this.f13171b && i9 != AbstractC1148q.m2344g0((ArrayList) this.f13170a.f13184e))) {
                z9 = true;
                i10 = i11;
                f8 = m6731b;
                break;
            } else {
                i9++;
                i10 = i11;
                f8 = m6731b;
            }
        }
        z9 = false;
        this.f13174e = f8;
        this.f13175f = i10;
        this.f13172c = z9;
        this.f13177h = arrayList;
        this.f13173d = C6446a.m11061h(j8);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            C3637r c3637r = (C3637r) arrayList.get(i12);
            ?? r8 = c3637r.f13185a.f13133f;
            ArrayList arrayList4 = new ArrayList(r8.size());
            int size3 = r8.size();
            for (int i13 = 0; i13 < size3; i13++) {
                C10334d c10334d = (C10334d) r8.get(i13);
                arrayList4.add(c10334d != null ? c10334d.m16548i(AbstractC10102f.m16042I(0.0f, c3637r.f13190f)) : null);
            }
            AbstractC1154w.m2361v0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.f13170a.f13181b).size()) {
            int size4 = ((List) this.f13170a.f13181b).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i14 = 0; i14 < size4; i14++) {
                arrayList5.add(null);
            }
            arrayList3 = AbstractC1147p.m2317c1(arrayList3, arrayList5);
        }
        this.f13176g = arrayList3;
    }

    /* renamed from: g */
    public static void m6753g(C3634o c3634o, InterfaceC10545u interfaceC10545u, long j8, C10519a0 c10519a0, C6308j c6308j, AbstractC10743e abstractC10743e) {
        interfaceC10545u.mo17011m();
        ArrayList arrayList = c3634o.f13177h;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3637r c3637r = (C3637r) arrayList.get(i8);
            c3637r.f13185a.m6735f(interfaceC10545u, j8, c10519a0, c6308j, abstractC10743e);
            interfaceC10545u.mo17008j(0.0f, c3637r.f13185a.m6731b());
        }
        interfaceC10545u.mo17009k();
    }

    /* renamed from: a */
    public final void m6754a(long j8, float[] fArr) {
        m6760h(C3616L.m6720e(j8));
        m6761i(C3616L.m6719d(j8));
        C5455v c5455v = new C5455v();
        c5455v.f22111m = 0;
        AbstractC4802a.m7942m(this.f13177h, j8, new C3633n(j8, fArr, c5455v, new C5454u()));
    }

    /* renamed from: b */
    public final float m6755b(int i8) {
        m6762j(i8);
        ArrayList arrayList = this.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        return c3620a.f13131d.m6885e(i8 - c3637r.f13188d) + c3637r.f13190f;
    }

    /* renamed from: c */
    public final int m6756c(float f8) {
        ArrayList arrayList = this.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7941l(arrayList, f8));
        int i8 = c3637r.f13187c - c3637r.f13186b;
        int i9 = c3637r.f13188d;
        if (i8 == 0) {
            return i9;
        }
        float f9 = f8 - c3637r.f13190f;
        C3721A c3721a = c3637r.f13185a.f13131d;
        return c3721a.f13506e.getLineForVertical(((int) f9) - c3721a.f13508g) + i9;
    }

    /* renamed from: d */
    public final float m6757d(int i8) {
        m6762j(i8);
        ArrayList arrayList = this.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        return c3620a.f13131d.m6887g(i8 - c3637r.f13188d) + c3637r.f13190f;
    }

    /* renamed from: e */
    public final int m6758e(long j8) {
        ArrayList arrayList = this.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7941l(arrayList, C10333c.m16534g(j8)));
        int i8 = c3637r.f13187c;
        int i9 = c3637r.f13186b;
        if (i8 - i9 == 0) {
            return i9;
        }
        long m16042I = AbstractC10102f.m16042I(C10333c.m16533f(j8), C10333c.m16534g(j8) - c3637r.f13190f);
        C3620a c3620a = c3637r.f13185a;
        int m16534g = (int) C10333c.m16534g(m16042I);
        C3721A c3721a = c3620a.f13131d;
        int i10 = m16534g - c3721a.f13508g;
        Layout layout = c3721a.f13506e;
        int lineForVertical = layout.getLineForVertical(i10);
        return layout.getOffsetForHorizontal(lineForVertical, (c3721a.m6882b(lineForVertical) * (-1)) + C10333c.m16533f(m16042I)) + i9;
    }

    /* renamed from: f */
    public final long m6759f(C10334d c10334d, int i8, C0061c c0061c) {
        long j8;
        long j9;
        ArrayList arrayList = this.f13177h;
        int m7941l = AbstractC4802a.m7941l(arrayList, c10334d.f44136b);
        float f8 = ((C3637r) arrayList.get(m7941l)).f13191g;
        float f9 = c10334d.f44138d;
        if (f8 >= f9 || m7941l == AbstractC1148q.m2344g0(arrayList)) {
            C3637r c3637r = (C3637r) arrayList.get(m7941l);
            return c3637r.m6768a(c3637r.f13185a.m6732c(c10334d.m16548i(AbstractC10102f.m16042I(0.0f, -c3637r.f13190f)), i8, c0061c), true);
        }
        int m7941l2 = AbstractC4802a.m7941l(arrayList, f9);
        long j10 = C3616L.f13119b;
        while (true) {
            j8 = C3616L.f13119b;
            if (!C3616L.m6716a(j10, j8) || m7941l > m7941l2) {
                break;
            }
            C3637r c3637r2 = (C3637r) arrayList.get(m7941l);
            j10 = c3637r2.m6768a(c3637r2.f13185a.m6732c(c10334d.m16548i(AbstractC10102f.m16042I(0.0f, -c3637r2.f13190f)), i8, c0061c), true);
            m7941l++;
        }
        if (C3616L.m6716a(j10, j8)) {
            return j8;
        }
        while (true) {
            j9 = C3616L.f13119b;
            if (!C3616L.m6716a(j8, j9) || m7941l > m7941l2) {
                break;
            }
            C3637r c3637r3 = (C3637r) arrayList.get(m7941l2);
            j8 = c3637r3.m6768a(c3637r3.f13185a.m6732c(c10334d.m16548i(AbstractC10102f.m16042I(0.0f, -c3637r3.f13190f)), i8, c0061c), true);
            m7941l2--;
        }
        return C3616L.m6716a(j8, j9) ? j10 : AbstractC3489c.m6471m((int) (j10 >> 32), (int) (4294967295L & j8));
    }

    /* renamed from: h */
    public final void m6760h(int i8) {
        C3636q c3636q = this.f13170a;
        if (i8 < 0 || i8 >= ((C3625f) c3636q.f13180a).f13147m.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("offset(", i8, ") is out of bounds [0, ");
            m16470x.append(((C3625f) c3636q.f13180a).f13147m.length());
            m16470x.append(')');
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
    }

    /* renamed from: i */
    public final void m6761i(int i8) {
        C3636q c3636q = this.f13170a;
        if (i8 < 0 || i8 > ((C3625f) c3636q.f13180a).f13147m.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("offset(", i8, ") is out of bounds [0, ");
            m16470x.append(((C3625f) c3636q.f13180a).f13147m.length());
            m16470x.append(']');
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
    }

    /* renamed from: j */
    public final void m6762j(int i8) {
        int i9 = this.f13175f;
        if (i8 < 0 || i8 >= i9) {
            throw new IllegalArgumentException(("lineIndex(" + i8 + ") is out of bounds [0, " + i9 + ')').toString());
        }
    }
}
