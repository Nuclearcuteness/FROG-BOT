package p407v;

import java.util.Arrays;
import p042E7.C0943p;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p384s.C10837q;
import p384s.C10838r;

/* renamed from: v.M */
/* loaded from: classes.dex */
public final class C11346M implements InterfaceC11407y {

    /* renamed from: a */
    public final C0943p f48132a;

    public C11346M(C0943p c0943p) {
        this.f48132a = c0943p;
    }

    @Override // p407v.InterfaceC11407y, p407v.InterfaceC11381l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C11342J0 mo18541a(C11328C0 c11328c0) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        char c6;
        C0943p c0943p = this.f48132a;
        C10838r c10838r = (C10838r) c0943p.f3376o;
        C10837q c10837q = new C10837q(c10838r.f46080e + 2);
        C10838r c10838r2 = new C10838r(c10838r.f46080e);
        int[] iArr3 = c10838r.f46077b;
        Object[] objArr3 = c10838r.f46078c;
        long[] jArr = c10838r.f46076a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j8 & 255) < 128) {
                            int i11 = (i8 << 3) + i10;
                            int i12 = iArr3[i11];
                            c6 = '\b';
                            C11345L c11345l = (C11345L) objArr3[i11];
                            c10837q.m17413a(i12);
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            c10838r2.m17427i(i12, new C11340I0((AbstractC11393r) c11328c0.f48066a.mo350c(c11345l.f48130a), c11345l.f48131b));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            c6 = '\b';
                        }
                        j8 >>= c6;
                        i10++;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!c10838r.m17420b(0)) {
            int i13 = c10837q.f46075b;
            if (i13 < 0) {
                throw new IndexOutOfBoundsException("Index 0 must be in 0.." + c10837q.f46075b);
            }
            c10837q.m17414b(i13 + 1);
            int[] iArr4 = c10837q.f46074a;
            int i14 = c10837q.f46075b;
            if (i14 != 0) {
                AbstractC1145n.m2265Y(1, 0, i14, iArr4, iArr4);
            }
            iArr4[0] = 0;
            c10837q.f46075b++;
        }
        if (!c10838r.m17420b(c0943p.f3375n)) {
            c10837q.m17413a(c0943p.f3375n);
        }
        int i15 = c10837q.f46075b;
        if (i15 != 0) {
            int[] iArr5 = c10837q.f46074a;
            AbstractC5444k.m9028h(iArr5, "<this>");
            Arrays.sort(iArr5, 0, i15);
        }
        return new C11342J0(c10837q, c10838r2, c0943p.f3375n, AbstractC11323A.f48061d);
    }
}
