package p282g5;

import p008B.AbstractC0203L;
import p162T.C4370i0;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: g5.i */
/* loaded from: classes.dex */
public final class C7503i {

    /* renamed from: a */
    public final C4370i0 f30948a;

    /* renamed from: b */
    public final long f30949b;

    /* renamed from: c */
    public final long f30950c;

    /* renamed from: d */
    public final long f30951d;

    /* renamed from: e */
    public final long f30952e;

    /* renamed from: f */
    public final long f30953f;

    /* renamed from: g */
    public final long f30954g;

    /* renamed from: h */
    public final long f30955h;

    /* renamed from: i */
    public final long f30956i;

    /* renamed from: j */
    public final long f30957j;

    /* renamed from: k */
    public final long f30958k;

    /* renamed from: l */
    public final long f30959l;

    public C7503i(C4370i0 c4370i0, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.f30948a = c4370i0;
        this.f30949b = j8;
        this.f30950c = j9;
        this.f30951d = j10;
        this.f30952e = j11;
        this.f30953f = j12;
        this.f30954g = j13;
        this.f30955h = j14;
        this.f30956i = j15;
        this.f30957j = j16;
        this.f30958k = j17;
        this.f30959l = j18;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7503i)) {
            return false;
        }
        C7503i c7503i = (C7503i) obj;
        return AbstractC5444k.m9023c(this.f30948a, c7503i.f30948a) && C10548x.m17062d(this.f30949b, c7503i.f30949b) && C10548x.m17062d(this.f30950c, c7503i.f30950c) && C10548x.m17062d(this.f30951d, c7503i.f30951d) && C10548x.m17062d(this.f30952e, c7503i.f30952e) && C10548x.m17062d(this.f30953f, c7503i.f30953f) && C10548x.m17062d(this.f30954g, c7503i.f30954g) && C10548x.m17062d(this.f30955h, c7503i.f30955h) && C10548x.m17062d(this.f30956i, c7503i.f30956i) && C10548x.m17062d(this.f30957j, c7503i.f30957j) && C10548x.m17062d(this.f30958k, c7503i.f30958k) && C10548x.m17062d(this.f30959l, c7503i.f30959l);
    }

    public final int hashCode() {
        int hashCode = this.f30948a.hashCode() * 31;
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f30959l) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(hashCode, this.f30949b, 31), this.f30950c, 31), this.f30951d, 31), this.f30952e, 31), this.f30953f, 31), this.f30954g, 31), this.f30955h, 31), this.f30956i, 31), this.f30957j, 31), this.f30958k, 31);
    }

    public final String toString() {
        String m17068j = C10548x.m17068j(this.f30949b);
        String m17068j2 = C10548x.m17068j(this.f30950c);
        String m17068j3 = C10548x.m17068j(this.f30951d);
        String m17068j4 = C10548x.m17068j(this.f30952e);
        String m17068j5 = C10548x.m17068j(this.f30953f);
        String m17068j6 = C10548x.m17068j(this.f30954g);
        String m17068j7 = C10548x.m17068j(this.f30955h);
        String m17068j8 = C10548x.m17068j(this.f30956i);
        String m17068j9 = C10548x.m17068j(this.f30957j);
        String m17068j10 = C10548x.m17068j(this.f30958k);
        String m17068j11 = C10548x.m17068j(this.f30959l);
        StringBuilder sb = new StringBuilder("AppColors(scheme=");
        sb.append(this.f30948a);
        sb.append(", text3=");
        sb.append(m17068j);
        sb.append(", line=");
        AbstractC0203L.m525z(sb, m17068j2, ", line2=", m17068j3, ", radioRing=");
        AbstractC0203L.m525z(sb, m17068j4, ", barTrack=", m17068j5, ", disabledFill=");
        AbstractC0203L.m525z(sb, m17068j6, ", disabledContent=", m17068j7, ", focusFill=");
        AbstractC0203L.m525z(sb, m17068j8, ", focusContent=", m17068j9, ", playerAccent=");
        sb.append(m17068j10);
        sb.append(", onPlayerAccent=");
        sb.append(m17068j11);
        sb.append(")");
        return sb.toString();
    }
}
