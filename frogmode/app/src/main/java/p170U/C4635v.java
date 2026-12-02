package p170U;

import java.util.List;
import p050F6.AbstractC1148q;
import p129P.AbstractC3489c;
import p162T.AbstractC4274M0;
import p162T.C4384l;
import p195W6.AbstractC5444k;
import p244c1.C6451f;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p271f3.AbstractC7166j;
import p278g1.InterfaceC7395v;
import p295i0.AbstractC7722a;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;

/* renamed from: U.v */
/* loaded from: classes3.dex */
public final class C4635v implements InterfaceC7395v {

    /* renamed from: a */
    public final long f17968a;

    /* renamed from: b */
    public final InterfaceC6447b f17969b;

    /* renamed from: c */
    public final int f17970c;

    /* renamed from: d */
    public final C4384l f17971d;

    /* renamed from: e */
    public final C4617d f17972e;

    /* renamed from: f */
    public final C4617d f17973f;

    /* renamed from: g */
    public final C4612Y f17974g;

    /* renamed from: h */
    public final C4612Y f17975h;

    /* renamed from: i */
    public final C4618e f17976i;

    /* renamed from: j */
    public final C4618e f17977j;

    /* renamed from: k */
    public final C4618e f17978k;

    /* renamed from: l */
    public final C4613Z f17979l;

    /* renamed from: m */
    public final C4613Z f17980m;

    public C4635v(long j8, InterfaceC6447b interfaceC6447b, C4384l c4384l) {
        int mo611N = interfaceC6447b.mo611N(AbstractC4274M0.f16164a);
        this.f17968a = j8;
        this.f17969b = interfaceC6447b;
        this.f17970c = mo611N;
        this.f17971d = c4384l;
        int mo611N2 = interfaceC6447b.mo611N(Float.intBitsToFloat((int) (j8 >> 32)));
        C7728g c7728g = C7723b.f31611y;
        this.f17972e = new C4617d(c7728g, c7728g, mo611N2);
        C7728g c7728g2 = C7723b.f31597A;
        this.f17973f = new C4617d(c7728g2, c7728g2, mo611N2);
        this.f17974g = new C4612Y(AbstractC7722a.f31595c);
        this.f17975h = new C4612Y(AbstractC7722a.f31596d);
        int mo611N3 = interfaceC6447b.mo611N(Float.intBitsToFloat((int) (j8 & 4294967295L)));
        C7729h c7729h = C7723b.f31608v;
        C7729h c7729h2 = C7723b.f31610x;
        this.f17976i = new C4618e(c7729h, c7729h2, mo611N3);
        this.f17977j = new C4618e(c7729h2, c7729h, mo611N3);
        this.f17978k = new C4618e(C7723b.f31609w, c7729h, mo611N3);
        this.f17979l = new C4613Z(c7729h, mo611N);
        this.f17980m = new C4613Z(c7729h2, mo611N);
    }

    @Override // p278g1.InterfaceC7395v
    /* renamed from: a */
    public final long mo5528a(C6455j c6455j, long j8, EnumC6458m enumC6458m, long j9) {
        long j10;
        char c6;
        int i8;
        int i9;
        int i10;
        int i11 = c6455j.f25996c;
        int i12 = c6455j.f25994a;
        int m11112a = c6455j.m11112a() / 2;
        int i13 = c6455j.f25995b;
        int i14 = (int) (j8 >> 32);
        List m2345h0 = AbstractC1148q.m2345h0(this.f17972e, this.f17973f, ((int) (AbstractC3489c.m6465j(((i11 - i12) / 2) + i12, m11112a + i13) >> 32)) < i14 / 2 ? this.f17974g : this.f17975h);
        int size = m2345h0.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size) {
                j10 = j8;
                c6 = 3;
                i8 = 0;
                break;
            }
            InterfaceC4594F interfaceC4594F = (InterfaceC4594F) m2345h0.get(i15);
            int i16 = (int) (j9 >> 32);
            int i17 = size;
            int i18 = i15;
            c6 = 3;
            j10 = j8;
            i8 = interfaceC4594F.mo7669a(c6455j, j10, i16, enumC6458m);
            if (i18 == AbstractC1148q.m2344g0(m2345h0) || (i8 >= 0 && i16 + i8 <= i14)) {
                break;
            }
            i15 = i18 + 1;
            size = i17;
        }
        int i19 = (int) (j10 & 4294967295L);
        C4613Z c4613z = ((int) (AbstractC3489c.m6465j(((c6455j.f25996c - i12) / 2) + i12, (c6455j.m11112a() / 2) + i13) & 4294967295L)) < i19 / 2 ? this.f17979l : this.f17980m;
        C4618e c4618e = this.f17976i;
        C4618e c4618e2 = this.f17977j;
        C4618e c4618e3 = this.f17978k;
        InterfaceC4595G[] interfaceC4595GArr = new InterfaceC4595G[4];
        interfaceC4595GArr[0] = c4618e;
        interfaceC4595GArr[1] = c4618e2;
        interfaceC4595GArr[2] = c4618e3;
        interfaceC4595GArr[c6] = c4613z;
        List m2345h02 = AbstractC1148q.m2345h0(interfaceC4595GArr);
        int size2 = m2345h02.size();
        for (int i20 = 0; i20 < size2; i20++) {
            int i21 = (int) (j9 & 4294967295L);
            int mo7670a = ((InterfaceC4595G) m2345h02.get(i20)).mo7670a(c6455j, j10, i21);
            if (i20 == AbstractC1148q.m2344g0(m2345h02) || (mo7670a >= (i10 = this.f17970c) && i21 + mo7670a <= i19 - i10)) {
                i9 = mo7670a;
                break;
            }
        }
        i9 = 0;
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        int i22 = (int) (m6465j >> 32);
        int i23 = (int) (m6465j & 4294967295L);
        this.f17971d.mo3i(c6455j, new C6455j(i22, i23, ((int) (j9 >> 32)) + i22, ((int) (j9 & 4294967295L)) + i23));
        return m6465j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4635v)) {
            return false;
        }
        C4635v c4635v = (C4635v) obj;
        return this.f17968a == c4635v.f17968a && AbstractC5444k.m9023c(this.f17969b, c4635v.f17969b) && this.f17970c == c4635v.f17970c && AbstractC5444k.m9023c(this.f17971d, c4635v.f17971d);
    }

    public final int hashCode() {
        return this.f17971d.hashCode() + ((((this.f17969b.hashCode() + (AbstractC7166j.m12518l(this.f17968a) * 31)) * 31) + this.f17970c) * 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) C6451f.m11069a(this.f17968a)) + ", density=" + this.f17969b + ", verticalMargin=" + this.f17970c + ", onPositionCalculated=" + this.f17971d + ')';
    }
}
