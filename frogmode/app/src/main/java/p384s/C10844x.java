package p384s;

import java.util.Arrays;
import p000A.InterfaceC0011l;
import p008B.C0208P;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p349o.AbstractC10303E;

/* renamed from: s.x */
/* loaded from: classes.dex */
public final class C10844x {

    /* renamed from: a */
    public Object[] f46110a = new Object[16];

    /* renamed from: b */
    public int f46111b;

    /* renamed from: a */
    public final void m17454a(Object obj) {
        int i8 = this.f46111b + 1;
        Object[] objArr = this.f46110a;
        if (objArr.length < i8) {
            Object[] copyOf = Arrays.copyOf(objArr, Math.max(i8, (objArr.length * 3) / 2));
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46110a = copyOf;
        }
        Object[] objArr2 = this.f46110a;
        int i9 = this.f46111b;
        objArr2[i9] = obj;
        this.f46111b = i9 + 1;
    }

    /* renamed from: b */
    public final int m17455b(Object obj) {
        int i8 = 0;
        if (obj == null) {
            Object[] objArr = this.f46110a;
            int i9 = this.f46111b;
            while (i8 < i9) {
                if (objArr[i8] == null) {
                    return i8;
                }
                i8++;
            }
            return -1;
        }
        Object[] objArr2 = this.f46110a;
        int i10 = this.f46111b;
        while (i8 < i10) {
            if (obj.equals(objArr2[i8])) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* renamed from: c */
    public final void m17456c(InterfaceC0011l interfaceC0011l) {
        int i8;
        int m17455b = m17455b(interfaceC0011l);
        if (m17455b >= 0) {
            if (m17455b < 0 || m17455b >= (i8 = this.f46111b)) {
                StringBuilder m16470x = AbstractC10303E.m16470x("Index ", m17455b, " must be in 0..");
                m16470x.append(this.f46111b - 1);
                throw new IndexOutOfBoundsException(m16470x.toString());
            }
            Object[] objArr = this.f46110a;
            Object obj = objArr[m17455b];
            if (m17455b != i8 - 1) {
                AbstractC1145n.m2266Z(m17455b, m17455b + 1, i8, objArr, objArr);
            }
            int i9 = this.f46111b - 1;
            this.f46111b = i9;
            objArr[i9] = null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10844x) {
            C10844x c10844x = (C10844x) obj;
            int i8 = c10844x.f46111b;
            int i9 = this.f46111b;
            if (i8 == i9) {
                Object[] objArr = this.f46110a;
                Object[] objArr2 = c10844x.f46110a;
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, i9);
                int i10 = m6345m0.f25935m;
                int i11 = m6345m0.f25936n;
                if (i10 > i11) {
                    return true;
                }
                while (AbstractC5444k.m9023c(objArr[i10], objArr2[i10])) {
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

    public final int hashCode() {
        Object[] objArr = this.f46110a;
        int i8 = this.f46111b;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            i9 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i9;
    }

    public final String toString() {
        C0208P c0208p = new C0208P(23, this);
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f46110a;
        int i8 = this.f46111b;
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i9];
            if (i9 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i9 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) c0208p.mo350c(obj));
            i9++;
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
