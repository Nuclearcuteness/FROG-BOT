package p368q0;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: q0.c */
/* loaded from: classes.dex */
public abstract class AbstractC10659c {

    /* renamed from: a */
    public final String f45414a;

    /* renamed from: b */
    public final long f45415b;

    /* renamed from: c */
    public final int f45416c;

    public AbstractC10659c(String str, long j8, int i8) {
        this.f45414a = str;
        this.f45415b = j8;
        this.f45416c = i8;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i8 < -1 || i8 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* renamed from: a */
    public abstract float mo17152a(int i8);

    /* renamed from: b */
    public abstract float mo17153b(int i8);

    /* renamed from: c */
    public boolean mo17154c() {
        return false;
    }

    /* renamed from: d */
    public abstract long mo17155d(float f8, float f9, float f10);

    /* renamed from: e */
    public abstract float mo17156e(float f8, float f9, float f10);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC10659c abstractC10659c = (AbstractC10659c) obj;
        if (this.f45416c == abstractC10659c.f45416c && AbstractC5444k.m9023c(this.f45414a, abstractC10659c.f45414a)) {
            return AbstractC10658b.m17150a(this.f45415b, abstractC10659c.f45415b);
        }
        return false;
    }

    /* renamed from: f */
    public abstract long mo17157f(float f8, float f9, float f10, float f11, AbstractC10659c abstractC10659c);

    public int hashCode() {
        int hashCode = this.f45414a.hashCode() * 31;
        int i8 = AbstractC10658b.f45413e;
        return ((AbstractC7166j.m12518l(this.f45415b) + hashCode) * 31) + this.f45416c;
    }

    public final String toString() {
        return this.f45414a + " (id=" + this.f45416c + ", model=" + ((Object) AbstractC10658b.m17151b(this.f45415b)) + ')';
    }
}
