package p384s;

import java.util.Arrays;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p349o.AbstractC10303E;

/* renamed from: s.q */
/* loaded from: classes.dex */
public final class C10837q {

    /* renamed from: a */
    public int[] f46074a;

    /* renamed from: b */
    public int f46075b;

    public C10837q(int i8) {
        this.f46074a = i8 == 0 ? AbstractC10831k.f46054a : new int[i8];
    }

    /* renamed from: a */
    public final void m17413a(int i8) {
        m17414b(this.f46075b + 1);
        int[] iArr = this.f46074a;
        int i9 = this.f46075b;
        iArr[i9] = i8;
        this.f46075b = i9 + 1;
    }

    /* renamed from: b */
    public final void m17414b(int i8) {
        int[] iArr = this.f46074a;
        if (iArr.length < i8) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i8, (iArr.length * 3) / 2));
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46074a = copyOf;
        }
    }

    /* renamed from: c */
    public final int m17415c(int i8) {
        if (i8 >= 0 && i8 < this.f46075b) {
            return this.f46074a[i8];
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Index ", i8, " must be in 0..");
        m16470x.append(this.f46075b - 1);
        throw new IndexOutOfBoundsException(m16470x.toString());
    }

    /* renamed from: d */
    public final void m17416d(int i8) {
        int[] iArr = this.f46074a;
        int i9 = this.f46075b;
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                i10 = -1;
                break;
            } else if (i8 == iArr[i10]) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            m17417e(i10);
        }
    }

    /* renamed from: e */
    public final int m17417e(int i8) {
        int i9;
        if (i8 < 0 || i8 >= (i9 = this.f46075b)) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Index ", i8, " must be in 0..");
            m16470x.append(this.f46075b - 1);
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        int[] iArr = this.f46074a;
        int i10 = iArr[i8];
        if (i8 != i9 - 1) {
            AbstractC1145n.m2265Y(i8, i8 + 1, i9, iArr, iArr);
        }
        this.f46075b--;
        return i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10837q) {
            C10837q c10837q = (C10837q) obj;
            int i8 = c10837q.f46075b;
            int i9 = this.f46075b;
            if (i8 == i9) {
                int[] iArr = this.f46074a;
                int[] iArr2 = c10837q.f46074a;
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, i9);
                int i10 = m6345m0.f25935m;
                int i11 = m6345m0.f25936n;
                if (i10 > i11) {
                    return true;
                }
                while (iArr[i10] == iArr2[i10]) {
                    if (i10 == i11) {
                        return true;
                    }
                    i10++;
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m17418f(int i8, int i9) {
        if (i8 < 0 || i8 >= this.f46075b) {
            StringBuilder m16470x = AbstractC10303E.m16470x("set index ", i8, " must be between 0 .. ");
            m16470x.append(this.f46075b - 1);
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        int[] iArr = this.f46074a;
        int i10 = iArr[i8];
        iArr[i8] = i9;
    }

    public final int hashCode() {
        int[] iArr = this.f46074a;
        int i8 = this.f46075b;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += iArr[i10] * 31;
        }
        return i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f46074a;
        int i8 = this.f46075b;
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                sb.append((CharSequence) "]");
                break;
            }
            int i10 = iArr[i9];
            if (i9 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i9 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i10);
            i9++;
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ C10837q() {
        this(16);
    }
}
