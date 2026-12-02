package p024C6;

import java.util.BitSet;

/* renamed from: C6.a */
/* loaded from: classes3.dex */
public final class C0464a implements Cloneable {

    /* renamed from: m */
    public BitSet f1624m = new BitSet();

    /* renamed from: n */
    public int f1625n = 0;

    /* renamed from: a */
    public final void m1164a(int i8, int i9) {
        if (i9 < 0 || i9 > 31 || (i8 >>> i9) != 0) {
            throw new IllegalArgumentException("Value out of range");
        }
        if (Integer.MAX_VALUE - this.f1625n < i9) {
            throw new IllegalStateException("Maximum length reached");
        }
        int i10 = i9 - 1;
        while (i10 >= 0) {
            this.f1624m.set(this.f1625n, C0466c.m1167f(i8, i10));
            i10--;
            this.f1625n++;
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0464a clone() {
        try {
            C0464a c0464a = (C0464a) super.clone();
            c0464a.f1624m = (BitSet) c0464a.f1624m.clone();
            return c0464a;
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }
}
