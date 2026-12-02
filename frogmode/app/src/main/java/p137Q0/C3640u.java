package p137Q0;

import p195W6.AbstractC5444k;
import p235b1.C6302d;
import p235b1.C6303e;
import p235b1.C6305g;
import p235b1.C6307i;
import p235b1.C6309k;
import p235b1.C6313o;
import p235b1.C6314p;
import p244c1.C6460o;
import p244c1.C6461p;
import p271f3.AbstractC7166j;

/* renamed from: Q0.u */
/* loaded from: classes.dex */
public final class C3640u {

    /* renamed from: a */
    public final int f13195a;

    /* renamed from: b */
    public final int f13196b;

    /* renamed from: c */
    public final long f13197c;

    /* renamed from: d */
    public final C6313o f13198d;

    /* renamed from: e */
    public final C3642w f13199e;

    /* renamed from: f */
    public final C6305g f13200f;

    /* renamed from: g */
    public final int f13201g;

    /* renamed from: h */
    public final int f13202h;

    /* renamed from: i */
    public final C6314p f13203i;

    public C3640u(int i8, int i9, long j8, C6313o c6313o, C3642w c3642w, C6305g c6305g, int i10, int i11, C6314p c6314p) {
        this.f13195a = i8;
        this.f13196b = i9;
        this.f13197c = j8;
        this.f13198d = c6313o;
        this.f13199e = c3642w;
        this.f13200f = c6305g;
        this.f13201g = i10;
        this.f13202h = i11;
        this.f13203i = c6314p;
        if (C6460o.m11151a(j8, C6460o.f26004c) || C6460o.m11153c(j8) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C6460o.m11153c(j8) + ')').toString());
    }

    /* renamed from: a */
    public final C3640u m6770a(C3640u c3640u) {
        if (c3640u == null) {
            return this;
        }
        return AbstractC3641v.m6771a(this, c3640u.f13195a, c3640u.f13196b, c3640u.f13197c, c3640u.f13198d, c3640u.f13199e, c3640u.f13200f, c3640u.f13201g, c3640u.f13202h, c3640u.f13203i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3640u)) {
            return false;
        }
        C3640u c3640u = (C3640u) obj;
        return this.f13195a == c3640u.f13195a && this.f13196b == c3640u.f13196b && C6460o.m11151a(this.f13197c, c3640u.f13197c) && AbstractC5444k.m9023c(this.f13198d, c3640u.f13198d) && AbstractC5444k.m9023c(this.f13199e, c3640u.f13199e) && AbstractC5444k.m9023c(this.f13200f, c3640u.f13200f) && this.f13201g == c3640u.f13201g && this.f13202h == c3640u.f13202h && AbstractC5444k.m9023c(this.f13203i, c3640u.f13203i);
    }

    public final int hashCode() {
        int i8 = ((this.f13195a * 31) + this.f13196b) * 31;
        C6461p[] c6461pArr = C6460o.f26003b;
        int m12518l = (AbstractC7166j.m12518l(this.f13197c) + i8) * 31;
        C6313o c6313o = this.f13198d;
        int hashCode = (m12518l + (c6313o != null ? c6313o.hashCode() : 0)) * 31;
        C3642w c3642w = this.f13199e;
        int hashCode2 = (hashCode + (c3642w != null ? c3642w.hashCode() : 0)) * 31;
        C6305g c6305g = this.f13200f;
        int hashCode3 = (((((hashCode2 + (c6305g != null ? c6305g.hashCode() : 0)) * 31) + this.f13201g) * 31) + this.f13202h) * 31;
        C6314p c6314p = this.f13203i;
        return hashCode3 + (c6314p != null ? c6314p.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C6307i.m10879a(this.f13195a)) + ", textDirection=" + ((Object) C6309k.m10880a(this.f13196b)) + ", lineHeight=" + ((Object) C6460o.m11154d(this.f13197c)) + ", textIndent=" + this.f13198d + ", platformStyle=" + this.f13199e + ", lineHeightStyle=" + this.f13200f + ", lineBreak=" + ((Object) C6303e.m10877a(this.f13201g)) + ", hyphens=" + ((Object) C6302d.m10876a(this.f13202h)) + ", textMotion=" + this.f13203i + ')';
    }
}
