package p173U2;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p008B.AbstractC0203L;
import p172U1.AbstractC4668T;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p199X1.C5642y;

/* renamed from: U2.a */
/* loaded from: classes3.dex */
public final class C4727a implements InterfaceC4666Q {

    /* renamed from: a */
    public final int f18715a;

    /* renamed from: b */
    public final String f18716b;

    /* renamed from: c */
    public final String f18717c;

    /* renamed from: d */
    public final int f18718d;

    /* renamed from: e */
    public final int f18719e;

    /* renamed from: f */
    public final int f18720f;

    /* renamed from: g */
    public final int f18721g;

    /* renamed from: h */
    public final byte[] f18722h;

    public C4727a(int i8, String str, String str2, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f18715a = i8;
        this.f18716b = str;
        this.f18717c = str2;
        this.f18718d = i9;
        this.f18719e = i10;
        this.f18720f = i11;
        this.f18721g = i12;
        this.f18722h = bArr;
    }

    /* renamed from: d */
    public static C4727a m7824d(C5642y c5642y) {
        int m9420n = c5642y.m9420n();
        String m7742q = AbstractC4668T.m7742q(c5642y.m9432z(c5642y.m9420n(), StandardCharsets.US_ASCII));
        String m9432z = c5642y.m9432z(c5642y.m9420n(), StandardCharsets.UTF_8);
        int m9420n2 = c5642y.m9420n();
        int m9420n3 = c5642y.m9420n();
        int m9420n4 = c5642y.m9420n();
        int m9420n5 = c5642y.m9420n();
        int m9420n6 = c5642y.m9420n();
        byte[] bArr = new byte[m9420n6];
        c5642y.m9418l(bArr, 0, m9420n6);
        return new C4727a(m9420n, m7742q, m9432z, m9420n2, m9420n3, m9420n4, m9420n5, bArr);
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        c4664o.m7718a(this.f18715a, this.f18722h);
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4727a.class == obj.getClass()) {
            C4727a c4727a = (C4727a) obj;
            if (this.f18715a == c4727a.f18715a && this.f18716b.equals(c4727a.f18716b) && this.f18717c.equals(c4727a.f18717c) && this.f18718d == c4727a.f18718d && this.f18719e == c4727a.f18719e && this.f18720f == c4727a.f18720f && this.f18721g == c4727a.f18721g && Arrays.equals(this.f18722h, c4727a.f18722h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18722h) + ((((((((AbstractC0203L.m503d(AbstractC0203L.m503d((527 + this.f18715a) * 31, 31, this.f18716b), 31, this.f18717c) + this.f18718d) * 31) + this.f18719e) * 31) + this.f18720f) * 31) + this.f18721g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f18716b + ", description=" + this.f18717c;
    }
}
