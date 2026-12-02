package p137Q0;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;
import p008B.AbstractC0203L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p064H2.C1426f;
import p085J7.AbstractC1957d;
import p086K.C1970c;
import p129P.AbstractC3489c;
import p146R0.C3721A;
import p176U5.AbstractC4802a;
import p195W6.AbstractC5444k;
import p235b1.EnumC6306h;
import p244c1.C6457l;
import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p395t2.AbstractC10980c;

/* renamed from: Q0.I */
/* loaded from: classes.dex */
public final class C3613I {

    /* renamed from: a */
    public final C3612H f13105a;

    /* renamed from: b */
    public final C3634o f13106b;

    /* renamed from: c */
    public final long f13107c;

    /* renamed from: d */
    public final float f13108d;

    /* renamed from: e */
    public final float f13109e;

    /* renamed from: f */
    public final ArrayList f13110f;

    public C3613I(C3612H c3612h, C3634o c3634o, long j8) {
        this.f13105a = c3612h;
        this.f13106b = c3634o;
        this.f13107c = j8;
        ArrayList arrayList = c3634o.f13177h;
        float f8 = 0.0f;
        this.f13108d = arrayList.isEmpty() ? 0.0f : ((C3637r) arrayList.get(0)).f13185a.f13131d.m6884d(0);
        if (!arrayList.isEmpty()) {
            C3637r c3637r = (C3637r) AbstractC1147p.m2307S0(arrayList);
            f8 = c3637r.f13185a.f13131d.m6884d(r4.f13507f - 1) + c3637r.f13190f;
        }
        this.f13109e = f8;
        this.f13110f = c3634o.f13176g;
    }

    /* renamed from: a */
    public final EnumC6306h m6698a(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6761i(i8);
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(i8 == length ? AbstractC1148q.m2344g0(arrayList) : AbstractC4802a.m7939j(i8, arrayList));
        return c3637r.f13185a.f13131d.f13506e.isRtlCharAt(c3637r.m6769b(i8)) ? EnumC6306h.f25488n : EnumC6306h.f25487m;
    }

    /* renamed from: b */
    public final C10334d m6699b(int i8) {
        float m6889i;
        float m6889i2;
        float m6888h;
        float m6888h2;
        C3634o c3634o = this.f13106b;
        c3634o.m6760h(i8);
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7939j(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int m6769b = c3637r.m6769b(i8);
        CharSequence charSequence = c3620a.f13132e;
        if (m6769b < 0 || m6769b >= charSequence.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("offset(", m6769b, ") is out of bounds [0,");
            m16470x.append(charSequence.length());
            m16470x.append(')');
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        C3721A c3721a = c3620a.f13131d;
        Layout layout = c3721a.f13506e;
        int lineForOffset = layout.getLineForOffset(m6769b);
        float m6887g = c3721a.m6887g(lineForOffset);
        float m6885e = c3721a.m6885e(lineForOffset);
        boolean z8 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(m6769b);
        if (!z8 || isRtlCharAt) {
            if (z8 && isRtlCharAt) {
                m6888h = c3721a.m6889i(m6769b, false);
                m6888h2 = c3721a.m6889i(m6769b + 1, true);
            } else if (isRtlCharAt) {
                m6888h = c3721a.m6888h(m6769b, false);
                m6888h2 = c3721a.m6888h(m6769b + 1, true);
            } else {
                m6889i = c3721a.m6889i(m6769b, false);
                m6889i2 = c3721a.m6889i(m6769b + 1, true);
            }
            float f8 = m6888h;
            m6889i = m6888h2;
            m6889i2 = f8;
        } else {
            m6889i = c3721a.m6888h(m6769b, false);
            m6889i2 = c3721a.m6888h(m6769b + 1, true);
        }
        RectF rectF = new RectF(m6889i, m6887g, m6889i2, m6885e);
        float f9 = rectF.left;
        float f10 = rectF.top;
        float f11 = rectF.right;
        float f12 = rectF.bottom;
        long m16042I = AbstractC10102f.m16042I(0.0f, c3637r.f13190f);
        return new C10334d(C10333c.m16533f(m16042I) + f9, C10333c.m16534g(m16042I) + f10, C10333c.m16533f(m16042I) + f11, C10333c.m16534g(m16042I) + f12);
    }

    /* renamed from: c */
    public final C10334d m6700c(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6761i(i8);
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(i8 == length ? AbstractC1148q.m2344g0(arrayList) : AbstractC4802a.m7939j(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int m6769b = c3637r.m6769b(i8);
        CharSequence charSequence = c3620a.f13132e;
        if (m6769b < 0 || m6769b > charSequence.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("offset(", m6769b, ") is out of bounds [0,");
            m16470x.append(charSequence.length());
            m16470x.append(']');
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        C3721A c3721a = c3620a.f13131d;
        float m6888h = c3721a.m6888h(m6769b, false);
        int lineForOffset = c3721a.f13506e.getLineForOffset(m6769b);
        float m6887g = c3721a.m6887g(lineForOffset);
        float m6885e = c3721a.m6885e(lineForOffset);
        long m16042I = AbstractC10102f.m16042I(0.0f, c3637r.f13190f);
        return new C10334d(C10333c.m16533f(m16042I) + m6888h, C10333c.m16534g(m16042I) + m6887g, C10333c.m16533f(m16042I) + m6888h, C10333c.m16534g(m16042I) + m6885e);
    }

    /* renamed from: d */
    public final boolean m6701d() {
        long j8 = this.f13107c;
        float f8 = (int) (j8 >> 32);
        C3634o c3634o = this.f13106b;
        return f8 < c3634o.f13173d || c3634o.f13172c || ((float) ((int) (j8 & 4294967295L))) < c3634o.f13174e;
    }

    /* renamed from: e */
    public final int m6702e(int i8, boolean z8) {
        int m6886f;
        C3634o c3634o = this.f13106b;
        c3634o.m6762j(i8);
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int i9 = i8 - c3637r.f13188d;
        C3721A c3721a = c3620a.f13131d;
        if (z8) {
            Layout layout = c3721a.f13506e;
            if (layout.getEllipsisStart(i9) == 0) {
                m6886f = c3721a.m6883c().m441l(i9);
            } else {
                m6886f = layout.getEllipsisStart(i9) + layout.getLineStart(i9);
            }
        } else {
            m6886f = c3721a.m6886f(i9);
        }
        return m6886f + c3637r.f13186b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3613I)) {
            return false;
        }
        C3613I c3613i = (C3613I) obj;
        return AbstractC5444k.m9023c(this.f13105a, c3613i.f13105a) && this.f13106b.equals(c3613i.f13106b) && C6457l.m11147a(this.f13107c, c3613i.f13107c) && this.f13108d == c3613i.f13108d && this.f13109e == c3613i.f13109e && AbstractC5444k.m9023c(this.f13110f, c3613i.f13110f);
    }

    /* renamed from: f */
    public final int m6703f(int i8) {
        C3634o c3634o = this.f13106b;
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(i8 >= length ? AbstractC1148q.m2344g0(arrayList) : i8 < 0 ? 0 : AbstractC4802a.m7939j(i8, arrayList));
        return c3637r.f13185a.f13131d.f13506e.getLineForOffset(c3637r.m6769b(i8)) + c3637r.f13188d;
    }

    /* renamed from: g */
    public final float m6704g(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6762j(i8);
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int i9 = i8 - c3637r.f13188d;
        C3721A c3721a = c3620a.f13131d;
        return c3721a.f13506e.getLineLeft(i9) + (i9 == c3721a.f13507f + (-1) ? c3721a.f13510i : 0.0f);
    }

    /* renamed from: h */
    public final float m6705h(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6762j(i8);
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int i9 = i8 - c3637r.f13188d;
        C3721A c3721a = c3620a.f13131d;
        return c3721a.f13506e.getLineRight(i9) + (i9 == c3721a.f13507f + (-1) ? c3721a.f13511j : 0.0f);
    }

    public final int hashCode() {
        return this.f13110f.hashCode() + AbstractC10980c.m17928j(this.f13109e, AbstractC10980c.m17928j(this.f13108d, (AbstractC7166j.m12518l(this.f13107c) + ((this.f13106b.hashCode() + (this.f13105a.hashCode() * 31)) * 31)) * 31, 31), 31);
    }

    /* renamed from: i */
    public final int m6706i(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6762j(i8);
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(AbstractC4802a.m7940k(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        return c3620a.f13131d.f13506e.getLineStart(i8 - c3637r.f13188d) + c3637r.f13186b;
    }

    /* renamed from: j */
    public final EnumC6306h m6707j(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6761i(i8);
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(i8 == length ? AbstractC1148q.m2344g0(arrayList) : AbstractC4802a.m7939j(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int m6769b = c3637r.m6769b(i8);
        C3721A c3721a = c3620a.f13131d;
        return c3721a.f13506e.getParagraphDirection(c3721a.f13506e.getLineForOffset(m6769b)) == 1 ? EnumC6306h.f25487m : EnumC6306h.f25488n;
    }

    /* renamed from: k */
    public final C10535k m6708k(int i8, int i9) {
        C3634o c3634o = this.f13106b;
        C3625f c3625f = (C3625f) c3634o.f13170a.f13180a;
        if (i8 < 0 || i8 > i9 || i9 > c3625f.f13147m.length()) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "Start(", ") or End(", ") is out of range [0..");
            m517r.append(c3625f.f13147m.length());
            m517r.append("), or start > end!");
            throw new IllegalArgumentException(m517r.toString().toString());
        }
        if (i8 == i9) {
            return AbstractC10513V.m16899i();
        }
        C10535k m16899i = AbstractC10513V.m16899i();
        AbstractC4802a.m7942m(c3634o.f13177h, AbstractC3489c.m6471m(i8, i9), new C1970c(m16899i, i8, i9, 1));
        return m16899i;
    }

    /* renamed from: l */
    public final long m6709l(int i8) {
        C3634o c3634o = this.f13106b;
        c3634o.m6761i(i8);
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(i8 == length ? AbstractC1148q.m2344g0(arrayList) : AbstractC4802a.m7939j(i8, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int m6769b = c3637r.m6769b(i8);
        C1426f m6890j = c3620a.f13131d.m6890j();
        return c3637r.m6768a(AbstractC3489c.m6471m(AbstractC1957d.m4091z(m6890j, m6769b), AbstractC1957d.m4090y(m6890j, m6769b)), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f13105a + ", multiParagraph=" + this.f13106b + ", size=" + ((Object) C6457l.m11148b(this.f13107c)) + ", firstBaseline=" + this.f13108d + ", lastBaseline=" + this.f13109e + ", placeholderRects=" + this.f13110f + ')';
    }
}
