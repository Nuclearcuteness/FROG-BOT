package p137Q0;

import p170U.AbstractC4633t;
import p180V0.AbstractC4860i;
import p180V0.C4863l;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p195W6.AbstractC5444k;
import p198X0.C5608b;
import p235b1.C6299a;
import p235b1.C6301c;
import p235b1.C6302d;
import p235b1.C6303e;
import p235b1.C6305g;
import p235b1.C6307i;
import p235b1.C6308j;
import p235b1.C6309k;
import p235b1.C6310l;
import p235b1.C6312n;
import p235b1.C6313o;
import p244c1.C6460o;
import p359p0.C10519a0;
import p359p0.C10548x;
import p377r0.AbstractC10743e;
import p377r0.C10746h;
import p395t2.AbstractC10980c;

/* renamed from: Q0.M */
/* loaded from: classes.dex */
public final class C3617M {

    /* renamed from: d */
    public static final C3617M f13122d = new C3617M(0, 0, null, null, 0, null, null, 0, 0, 16777215);

    /* renamed from: a */
    public final C3608D f13123a;

    /* renamed from: b */
    public final C3640u f13124b;

    /* renamed from: c */
    public final C3644y f13125c;

    public C3617M(C3608D c3608d, C3640u c3640u, C3644y c3644y) {
        this.f13123a = c3608d;
        this.f13124b = c3640u;
        this.f13125c = c3644y;
    }

    /* renamed from: a */
    public static C3617M m6723a(C3617M c3617m, long j8, long j9, C4871t c4871t, AbstractC4860i abstractC4860i, long j10, C10519a0 c10519a0, AbstractC10743e abstractC10743e, int i8, long j11, C6305g c6305g, int i9) {
        long j12;
        long j13;
        C3644y c3644y = AbstractC4633t.f17963a;
        long mo10872b = (i9 & 1) != 0 ? c3617m.f13123a.f13072a.mo10872b() : j8;
        long j14 = (i9 & 2) != 0 ? c3617m.f13123a.f13073b : j9;
        C4871t c4871t2 = (i9 & 4) != 0 ? c3617m.f13123a.f13074c : c4871t;
        C3608D c3608d = c3617m.f13123a;
        C4867p c4867p = c3608d.f13075d;
        C4868q c4868q = c3608d.f13076e;
        AbstractC4860i abstractC4860i2 = (i9 & 32) != 0 ? c3608d.f13077f : abstractC4860i;
        String str = (i9 & 64) != 0 ? c3608d.f13078g : "tnum";
        long j15 = (i9 & 128) != 0 ? c3608d.f13079h : j10;
        C6299a c6299a = c3608d.f13080i;
        C6312n c6312n = c3608d.f13081j;
        C5608b c5608b = c3608d.f13082k;
        long j16 = c3608d.f13083l;
        C6308j c6308j = c3608d.f13084m;
        C10519a0 c10519a02 = (i9 & 8192) != 0 ? c3608d.f13085n : c10519a0;
        AbstractC10743e abstractC10743e2 = (i9 & 16384) != 0 ? c3608d.f13087p : abstractC10743e;
        int i10 = (32768 & i9) != 0 ? c3617m.f13124b.f13195a : i8;
        C3640u c3640u = c3617m.f13124b;
        int i11 = i10;
        int i12 = c3640u.f13196b;
        if ((i9 & 131072) != 0) {
            j12 = j16;
            j13 = c3640u.f13197c;
        } else {
            j12 = j16;
            j13 = j11;
        }
        C6313o c6313o = c3640u.f13198d;
        C3644y c3644y2 = (i9 & 524288) != 0 ? c3617m.f13125c : c3644y;
        return new C3617M(new C3608D(C10548x.m17062d(mo10872b, c3608d.f13072a.mo10872b()) ? c3608d.f13072a : mo10872b != 16 ? new C6301c(mo10872b) : C6310l.f25496a, j14, c4871t2, c4867p, c4868q, abstractC4860i2, str, j15, c6299a, c6312n, c5608b, j12, c6308j, c10519a02, c3644y2 != null ? c3644y2.f13209a : null, abstractC10743e2), new C3640u(i11, i12, j13, c6313o, c3644y2 != null ? c3644y2.f13210b : null, (i9 & 1048576) != 0 ? c3640u.f13200f : c6305g, c3640u.f13201g, c3640u.f13202h, c3640u.f13203i), c3644y2);
    }

    /* renamed from: e */
    public static C3617M m6724e(C3617M c3617m, long j8, long j9, C4871t c4871t, AbstractC4860i abstractC4860i, long j10, int i8, long j11, int i9) {
        long j12 = (i9 & 2) != 0 ? C6460o.f26004c : j9;
        C4871t c4871t2 = (i9 & 4) != 0 ? null : c4871t;
        AbstractC4860i abstractC4860i2 = (i9 & 32) != 0 ? null : abstractC4860i;
        long j13 = (i9 & 128) != 0 ? C6460o.f26004c : j10;
        long j14 = C10548x.f44721i;
        int i10 = (32768 & i9) != 0 ? Integer.MIN_VALUE : i8;
        long j15 = (i9 & 131072) != 0 ? C6460o.f26004c : j11;
        C3608D m6695a = AbstractC3610F.m6695a(c3617m.f13123a, j8, null, Float.NaN, j12, c4871t2, null, null, abstractC4860i2, null, j13, null, null, null, j14, null, null, null, null);
        C3640u m6771a = AbstractC3641v.m6771a(c3617m.f13124b, i10, Integer.MIN_VALUE, j15, null, null, null, 0, Integer.MIN_VALUE, null);
        return (c3617m.f13123a == m6695a && c3617m.f13124b == m6771a) ? c3617m : new C3617M(m6695a, m6771a);
    }

    /* renamed from: b */
    public final long m6725b() {
        return this.f13123a.f13072a.mo10872b();
    }

    /* renamed from: c */
    public final boolean m6726c(C3617M c3617m) {
        if (this != c3617m) {
            return AbstractC5444k.m9023c(this.f13124b, c3617m.f13124b) && this.f13123a.m6692a(c3617m.f13123a);
        }
        return true;
    }

    /* renamed from: d */
    public final C3617M m6727d(C3617M c3617m) {
        return (c3617m == null || c3617m.equals(f13122d)) ? this : new C3617M(this.f13123a.m6694c(c3617m.f13123a), this.f13124b.m6770a(c3617m.f13124b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3617M)) {
            return false;
        }
        C3617M c3617m = (C3617M) obj;
        return AbstractC5444k.m9023c(this.f13123a, c3617m.f13123a) && AbstractC5444k.m9023c(this.f13124b, c3617m.f13124b) && AbstractC5444k.m9023c(this.f13125c, c3617m.f13125c);
    }

    public final int hashCode() {
        int hashCode = (this.f13124b.hashCode() + (this.f13123a.hashCode() * 31)) * 31;
        C3644y c3644y = this.f13125c;
        return hashCode + (c3644y != null ? c3644y.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C10548x.m17068j(m6725b()));
        sb.append(", brush=");
        C3608D c3608d = this.f13123a;
        sb.append(c3608d.f13072a.mo10875e());
        sb.append(", alpha=");
        sb.append(c3608d.f13072a.mo10871a());
        sb.append(", fontSize=");
        sb.append((Object) C6460o.m11154d(c3608d.f13073b));
        sb.append(", fontWeight=");
        sb.append(c3608d.f13074c);
        sb.append(", fontStyle=");
        sb.append(c3608d.f13075d);
        sb.append(", fontSynthesis=");
        sb.append(c3608d.f13076e);
        sb.append(", fontFamily=");
        sb.append(c3608d.f13077f);
        sb.append(", fontFeatureSettings=");
        sb.append(c3608d.f13078g);
        sb.append(", letterSpacing=");
        sb.append((Object) C6460o.m11154d(c3608d.f13079h));
        sb.append(", baselineShift=");
        sb.append(c3608d.f13080i);
        sb.append(", textGeometricTransform=");
        sb.append(c3608d.f13081j);
        sb.append(", localeList=");
        sb.append(c3608d.f13082k);
        sb.append(", background=");
        AbstractC10980c.m17934p(c3608d.f13083l, ", textDecoration=", sb);
        sb.append(c3608d.f13084m);
        sb.append(", shadow=");
        sb.append(c3608d.f13085n);
        sb.append(", drawStyle=");
        sb.append(c3608d.f13087p);
        sb.append(", textAlign=");
        C3640u c3640u = this.f13124b;
        sb.append((Object) C6307i.m10879a(c3640u.f13195a));
        sb.append(", textDirection=");
        sb.append((Object) C6309k.m10880a(c3640u.f13196b));
        sb.append(", lineHeight=");
        sb.append((Object) C6460o.m11154d(c3640u.f13197c));
        sb.append(", textIndent=");
        sb.append(c3640u.f13198d);
        sb.append(", platformStyle=");
        sb.append(this.f13125c);
        sb.append(", lineHeightStyle=");
        sb.append(c3640u.f13200f);
        sb.append(", lineBreak=");
        sb.append((Object) C6303e.m10877a(c3640u.f13201g));
        sb.append(", hyphens=");
        sb.append((Object) C6302d.m10876a(c3640u.f13202h));
        sb.append(", textMotion=");
        sb.append(c3640u.f13203i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3617M(C3608D c3608d, C3640u c3640u) {
        this(c3608d, c3640u, (r0 == null && r1 == null) ? null : new C3644y(r0, r1));
        C3643x c3643x = c3608d.f13086o;
        C3642w c3642w = c3640u.f13199e;
    }

    public C3617M(long j8, long j9, C4871t c4871t, C4863l c4863l, long j10, C10519a0 c10519a0, C10746h c10746h, int i8, long j11, int i9) {
        this(new C3608D((i9 & 1) != 0 ? C10548x.f44721i : j8, (i9 & 2) != 0 ? C6460o.f26004c : j9, (i9 & 4) != 0 ? null : c4871t, (C4867p) null, (C4868q) null, (i9 & 32) != 0 ? null : c4863l, (i9 & 64) != 0 ? null : "tnum", (i9 & 128) != 0 ? C6460o.f26004c : j10, (C6299a) null, (C6312n) null, (C5608b) null, C10548x.f44721i, (C6308j) null, (i9 & 8192) != 0 ? null : c10519a0, (C3643x) null, (i9 & 16384) != 0 ? null : c10746h), new C3640u((32768 & i9) != 0 ? Integer.MIN_VALUE : i8, Integer.MIN_VALUE, (i9 & 131072) != 0 ? C6460o.f26004c : j11, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
