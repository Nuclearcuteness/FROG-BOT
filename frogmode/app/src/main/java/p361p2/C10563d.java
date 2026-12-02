package p361p2;

import p129P.AbstractC3489c;
import p304j$.util.Objects;

/* renamed from: p2.d */
/* loaded from: classes3.dex */
public final class C10563d {

    /* renamed from: a */
    public final String f44764a;

    /* renamed from: b */
    public final int f44765b;

    /* renamed from: c */
    public final double f44766c;

    /* renamed from: d */
    public final String f44767d;

    public C10563d(double d8, String str) {
        this.f44764a = str;
        this.f44765b = 2;
        this.f44766c = d8;
        this.f44767d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10563d)) {
            return false;
        }
        C10563d c10563d = (C10563d) obj;
        return this.f44765b == c10563d.f44765b && Double.compare(this.f44766c, c10563d.f44766c) == 0 && Objects.equals(this.f44764a, c10563d.f44764a) && Objects.equals(this.f44767d, c10563d.f44767d);
    }

    public final int hashCode() {
        return Objects.hash(this.f44764a, Integer.valueOf(this.f44765b), Double.valueOf(this.f44766c), this.f44767d);
    }

    public C10563d(String str, int i8, String str2) {
        boolean z8 = true;
        if (i8 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z8 = false;
        }
        AbstractC3489c.m6426F(z8);
        this.f44764a = str;
        this.f44765b = i8;
        this.f44767d = str2;
        this.f44766c = 0.0d;
    }
}
