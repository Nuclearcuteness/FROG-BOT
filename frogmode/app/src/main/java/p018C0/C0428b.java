package p018C0;

import java.util.Arrays;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: C0.b */
/* loaded from: classes3.dex */
public final class C0428b {

    /* renamed from: a */
    public int f1522a;

    /* renamed from: b */
    public long[] f1523b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0428b(int i8, boolean z8) {
        this(32);
        switch (i8) {
            case 1:
                break;
            default:
                this.f1523b = new long[2];
                break;
        }
    }

    /* renamed from: a */
    public void m1011a(long j8) {
        int i8 = this.f1522a;
        long[] jArr = this.f1523b;
        if (i8 == jArr.length) {
            this.f1523b = Arrays.copyOf(jArr, i8 * 2);
        }
        long[] jArr2 = this.f1523b;
        int i9 = this.f1522a;
        this.f1522a = i9 + 1;
        jArr2[i9] = j8;
    }

    /* renamed from: b */
    public void m1012b(long j8) {
        if (m1015e(j8)) {
            return;
        }
        int i8 = this.f1522a;
        long[] jArr = this.f1523b;
        if (i8 >= jArr.length) {
            long[] copyOf = Arrays.copyOf(jArr, Math.max(i8 + 1, jArr.length * 2));
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f1523b = copyOf;
        }
        this.f1523b[i8] = j8;
        if (i8 >= this.f1522a) {
            this.f1522a = i8 + 1;
        }
    }

    /* renamed from: c */
    public void m1013c(long[] jArr) {
        int length = this.f1522a + jArr.length;
        long[] jArr2 = this.f1523b;
        if (length > jArr2.length) {
            this.f1523b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f1523b, this.f1522a, jArr.length);
        this.f1522a = length;
    }

    /* renamed from: d */
    public void m1014d() {
        this.f1522a = 0;
    }

    /* renamed from: e */
    public boolean m1015e(long j8) {
        int i8 = this.f1522a;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f1523b[i9] == j8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public long m1016f(int i8) {
        if (i8 >= 0 && i8 < this.f1522a) {
            return this.f1523b[i8];
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Invalid index ", i8, ", size is ");
        m16470x.append(this.f1522a);
        throw new IndexOutOfBoundsException(m16470x.toString());
    }

    /* renamed from: g */
    public long m1017g(int i8) {
        return this.f1523b[i8];
    }

    /* renamed from: h */
    public int m1018h() {
        return this.f1522a;
    }

    /* renamed from: i */
    public boolean m1019i() {
        return this.f1522a == 0;
    }

    /* renamed from: j */
    public boolean m1020j(long j8) {
        int i8 = this.f1522a;
        for (int i9 = 0; i9 < i8; i9++) {
            if (j8 == this.f1523b[i9]) {
                m1022l(i9);
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public void m1021k(long j8) {
        m1020j(j8);
    }

    /* renamed from: l */
    public void m1022l(int i8) {
        int i9 = this.f1522a;
        if (i8 < i9) {
            int i10 = i9 - 1;
            while (i8 < i10) {
                long[] jArr = this.f1523b;
                int i11 = i8 + 1;
                jArr[i8] = jArr[i11];
                i8 = i11;
            }
            this.f1522a--;
        }
    }

    /* renamed from: m */
    public int m1023m() {
        return this.f1522a;
    }

    public C0428b(int i8) {
        this.f1523b = new long[i8];
    }
}
