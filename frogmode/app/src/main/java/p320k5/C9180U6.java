package p320k5;

import p008B.AbstractC0203L;
import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: k5.U6 */
/* loaded from: classes3.dex */
public final class C9180U6 {

    /* renamed from: a */
    public final long f38620a;

    /* renamed from: b */
    public final long f38621b;

    /* renamed from: c */
    public final long f38622c;

    /* renamed from: d */
    public final long f38623d;

    /* renamed from: e */
    public final long f38624e;

    /* renamed from: f */
    public final long f38625f;

    /* renamed from: g */
    public final long f38626g;

    /* renamed from: h */
    public final long f38627h;

    /* renamed from: i */
    public final long f38628i;

    /* renamed from: j */
    public final long f38629j;

    /* renamed from: k */
    public final long f38630k;

    /* renamed from: l */
    public final long f38631l;

    public C9180U6(long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f38620a = j8;
        this.f38621b = j9;
        this.f38622c = j10;
        this.f38623d = j11;
        this.f38624e = j12;
        this.f38625f = j13;
        this.f38626g = j14;
        this.f38627h = j15;
        this.f38628i = j16;
        this.f38629j = j17;
        this.f38630k = j18;
        this.f38631l = j19;
    }

    /* renamed from: a */
    public final long m15302a() {
        return this.f38620a;
    }

    /* renamed from: b */
    public final long m15303b() {
        return this.f38630k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9180U6)) {
            return false;
        }
        C9180U6 c9180u6 = (C9180U6) obj;
        return C10548x.m17062d(this.f38620a, c9180u6.f38620a) && C10548x.m17062d(this.f38621b, c9180u6.f38621b) && C10548x.m17062d(this.f38622c, c9180u6.f38622c) && C10548x.m17062d(this.f38623d, c9180u6.f38623d) && C10548x.m17062d(this.f38624e, c9180u6.f38624e) && C10548x.m17062d(this.f38625f, c9180u6.f38625f) && C10548x.m17062d(this.f38626g, c9180u6.f38626g) && C10548x.m17062d(this.f38627h, c9180u6.f38627h) && C10548x.m17062d(this.f38628i, c9180u6.f38628i) && C10548x.m17062d(this.f38629j, c9180u6.f38629j) && C10548x.m17062d(this.f38630k, c9180u6.f38630k) && C10548x.m17062d(this.f38631l, c9180u6.f38631l);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f38631l) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f38620a) * 31, this.f38621b, 31), this.f38622c, 31), this.f38623d, 31), this.f38624e, 31), this.f38625f, 31), this.f38626g, 31), this.f38627h, 31), this.f38628i, 31), this.f38629j, 31), this.f38630k, 31);
    }

    public final String toString() {
        String m17068j = C10548x.m17068j(this.f38620a);
        String m17068j2 = C10548x.m17068j(this.f38621b);
        String m17068j3 = C10548x.m17068j(this.f38622c);
        String m17068j4 = C10548x.m17068j(this.f38623d);
        String m17068j5 = C10548x.m17068j(this.f38624e);
        String m17068j6 = C10548x.m17068j(this.f38625f);
        String m17068j7 = C10548x.m17068j(this.f38626g);
        String m17068j8 = C10548x.m17068j(this.f38627h);
        String m17068j9 = C10548x.m17068j(this.f38628i);
        String m17068j10 = C10548x.m17068j(this.f38629j);
        String m17068j11 = C10548x.m17068j(this.f38630k);
        String m17068j12 = C10548x.m17068j(this.f38631l);
        StringBuilder m519t = AbstractC0203L.m519t("Palette(accent=", m17068j, ", accent2=", m17068j2, ", hot=");
        AbstractC0203L.m525z(m519t, m17068j3, ", accentSoft=", m17068j4, ", onAccent=");
        AbstractC0203L.m525z(m519t, m17068j5, ", bg=", m17068j6, ", bgHigh=");
        AbstractC0203L.m525z(m519t, m17068j7, ", surface=", m17068j8, ", surfaceHigh=");
        AbstractC0203L.m525z(m519t, m17068j9, ", outline=", m17068j10, ", text=");
        m519t.append(m17068j11);
        m519t.append(", textDim=");
        m519t.append(m17068j12);
        m519t.append(")");
        return m519t.toString();
    }
}
