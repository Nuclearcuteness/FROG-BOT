package p043F;

import java.util.List;
import p044F0.AbstractC1007U;
import p244c1.EnumC6458m;
import p295i0.C7729h;
import p295i0.InterfaceC7724c;
import p432y.EnumC11999d0;

/* renamed from: F.l */
/* loaded from: classes.dex */
public final class C0973l {

    /* renamed from: a */
    public final int f3527a;

    /* renamed from: b */
    public final int f3528b;

    /* renamed from: c */
    public final List f3529c;

    /* renamed from: d */
    public final long f3530d;

    /* renamed from: e */
    public final Object f3531e;

    /* renamed from: f */
    public final InterfaceC7724c f3532f;

    /* renamed from: g */
    public final C7729h f3533g;

    /* renamed from: h */
    public final EnumC6458m f3534h;

    /* renamed from: i */
    public final boolean f3535i;

    /* renamed from: j */
    public final boolean f3536j;

    /* renamed from: k */
    public final int f3537k;

    /* renamed from: l */
    public final int[] f3538l;

    /* renamed from: m */
    public int f3539m;

    /* renamed from: n */
    public int f3540n;

    public C0973l(int i8, int i9, List list, long j8, Object obj, EnumC11999d0 enumC11999d0, InterfaceC7724c interfaceC7724c, C7729h c7729h, EnumC6458m enumC6458m, boolean z8) {
        this.f3527a = i8;
        this.f3528b = i9;
        this.f3529c = list;
        this.f3530d = j8;
        this.f3531e = obj;
        this.f3532f = interfaceC7724c;
        this.f3533g = c7729h;
        this.f3534h = enumC6458m;
        this.f3535i = z8;
        this.f3536j = enumC11999d0 == EnumC11999d0.f50656m;
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i11);
            i10 = Math.max(i10, !this.f3536j ? abstractC1007U.f3639n : abstractC1007U.f3638m);
        }
        this.f3537k = i10;
        this.f3538l = new int[this.f3529c.size() * 2];
        this.f3540n = Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final void m2062a(int i8) {
        this.f3539m += i8;
        int[] iArr = this.f3538l;
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            boolean z8 = this.f3536j;
            if ((z8 && i9 % 2 == 1) || (!z8 && i9 % 2 == 0)) {
                iArr[i9] = iArr[i9] + i8;
            }
        }
    }

    /* renamed from: b */
    public final void m2063b(int i8, int i9, int i10) {
        int i11;
        this.f3539m = i8;
        boolean z8 = this.f3536j;
        this.f3540n = z8 ? i10 : i9;
        List list = this.f3529c;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i12);
            int i13 = i12 * 2;
            int[] iArr = this.f3538l;
            if (z8) {
                InterfaceC7724c interfaceC7724c = this.f3532f;
                if (interfaceC7724c == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i13] = interfaceC7724c.mo13354a(abstractC1007U.f3638m, i9, this.f3534h);
                iArr[i13 + 1] = i8;
                i11 = abstractC1007U.f3639n;
            } else {
                iArr[i13] = i8;
                int i14 = i13 + 1;
                C7729h c7729h = this.f3533g;
                if (c7729h == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr[i14] = c7729h.m13356a(abstractC1007U.f3639n, i10);
                i11 = abstractC1007U.f3638m;
            }
            i8 += i11;
        }
    }
}
