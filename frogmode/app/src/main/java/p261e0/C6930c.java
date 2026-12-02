package p261e0;

import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* renamed from: e0.c */
/* loaded from: classes.dex */
public final class C6930c {

    /* renamed from: a */
    public int f27768a = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f27768a);
        sb.append(")@");
        int hashCode = hashCode();
        AbstractC3487a.m6356w(16);
        String num = Integer.toString(hashCode, 16);
        AbstractC5444k.m9027g(num, "toString(this, checkRadix(radix))");
        sb.append(num);
        return sb.toString();
    }
}
