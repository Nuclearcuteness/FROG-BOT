package p384s;

import java.util.Arrays;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.I */
/* loaded from: classes.dex */
public final class C10818I implements Cloneable {

    /* renamed from: m */
    public /* synthetic */ boolean f46026m;

    /* renamed from: n */
    public /* synthetic */ int[] f46027n;

    /* renamed from: o */
    public /* synthetic */ Object[] f46028o;

    /* renamed from: p */
    public /* synthetic */ int f46029p;

    public C10818I(int i8) {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 40;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (40 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 4;
        this.f46027n = new int[i12];
        this.f46028o = new Object[i12];
    }

    /* renamed from: a */
    public final void m17376a(int i8, Object obj) {
        int i9 = this.f46029p;
        if (i9 != 0 && i8 <= this.f46027n[i9 - 1]) {
            m17380e(i8, obj);
            return;
        }
        if (this.f46026m && i9 >= this.f46027n.length) {
            AbstractC10819J.m17383a(this);
        }
        int i10 = this.f46029p;
        if (i10 >= this.f46027n.length) {
            int i11 = (i10 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] copyOf = Arrays.copyOf(this.f46027n, i14);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46027n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46028o, i14);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46028o = copyOf2;
        }
        this.f46027n[i10] = i8;
        this.f46028o[i10] = obj;
        this.f46029p = i10 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C10818I clone() {
        Object clone = super.clone();
        AbstractC5444k.m9026f(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C10818I c10818i = (C10818I) clone;
        c10818i.f46027n = (int[]) this.f46027n.clone();
        c10818i.f46028o = (Object[]) this.f46028o.clone();
        return c10818i;
    }

    /* renamed from: c */
    public final Object m17378c(int i8) {
        Object obj;
        int m17734a = AbstractC10901a.m17734a(this.f46029p, i8, this.f46027n);
        if (m17734a < 0 || (obj = this.f46028o[m17734a]) == AbstractC10819J.f46030a) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public final int m17379d(int i8) {
        if (this.f46026m) {
            AbstractC10819J.m17383a(this);
        }
        return this.f46027n[i8];
    }

    /* renamed from: e */
    public final void m17380e(int i8, Object obj) {
        int m17734a = AbstractC10901a.m17734a(this.f46029p, i8, this.f46027n);
        if (m17734a >= 0) {
            this.f46028o[m17734a] = obj;
            return;
        }
        int i9 = ~m17734a;
        int i10 = this.f46029p;
        if (i9 < i10) {
            Object[] objArr = this.f46028o;
            if (objArr[i9] == AbstractC10819J.f46030a) {
                this.f46027n[i9] = i8;
                objArr[i9] = obj;
                return;
            }
        }
        if (this.f46026m && i10 >= this.f46027n.length) {
            AbstractC10819J.m17383a(this);
            i9 = ~AbstractC10901a.m17734a(this.f46029p, i8, this.f46027n);
        }
        int i11 = this.f46029p;
        if (i11 >= this.f46027n.length) {
            int i12 = (i11 + 1) * 4;
            int i13 = 4;
            while (true) {
                if (i13 >= 32) {
                    break;
                }
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
                i13++;
            }
            int i15 = i12 / 4;
            int[] copyOf = Arrays.copyOf(this.f46027n, i15);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46027n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46028o, i15);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46028o = copyOf2;
        }
        int i16 = this.f46029p;
        if (i16 - i9 != 0) {
            int[] iArr = this.f46027n;
            int i17 = i9 + 1;
            AbstractC1145n.m2265Y(i17, i9, i16, iArr, iArr);
            Object[] objArr2 = this.f46028o;
            AbstractC1145n.m2266Z(i17, i9, this.f46029p, objArr2, objArr2);
        }
        this.f46027n[i9] = i8;
        this.f46028o[i9] = obj;
        this.f46029p++;
    }

    /* renamed from: f */
    public final int m17381f() {
        if (this.f46026m) {
            AbstractC10819J.m17383a(this);
        }
        return this.f46029p;
    }

    /* renamed from: g */
    public final Object m17382g(int i8) {
        if (this.f46026m) {
            AbstractC10819J.m17383a(this);
        }
        return this.f46028o[i8];
    }

    public final String toString() {
        if (m17381f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f46029p * 28);
        sb.append('{');
        int i8 = this.f46029p;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(m17379d(i9));
            sb.append('=');
            Object m17382g = m17382g(i9);
            if (m17382g != this) {
                sb.append(m17382g);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "buffer.toString()");
        return sb2;
    }
}
