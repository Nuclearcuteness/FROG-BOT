package p208Y1;

import java.util.ArrayList;
import java.util.Arrays;
import p008B.AbstractC0203L;
import p028D1.C0548t;
import p129P.AbstractC3489c;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6453h;

/* renamed from: Y1.a */
/* loaded from: classes3.dex */
public final class C5720a implements InterfaceC4666Q {

    /* renamed from: a */
    public final String f22672a;

    /* renamed from: b */
    public final byte[] f22673b;

    /* renamed from: c */
    public final int f22674c;

    /* renamed from: d */
    public final int f22675d;

    public C5720a(String str, byte[] bArr, int i8, int i9) {
        boolean z8;
        byte b8;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                AbstractC3489c.m6489z(i9 == 23 && bArr.length == 4);
                break;
            case "auxiliary.tracks.interleaved":
                if (i9 != 75 || bArr.length != 1 || ((b8 = bArr[0]) != 0 && b8 != 1)) {
                    z8 = false;
                }
                AbstractC3489c.m6489z(z8);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                AbstractC3489c.m6489z(i9 == 78 && bArr.length == 8);
                break;
            case "auxiliary.tracks.map":
                AbstractC3489c.m6489z(i9 == 0);
                break;
        }
        this.f22672a = str;
        this.f22673b = bArr;
        this.f22674c = i8;
        this.f22675d = i9;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final /* synthetic */ void mo7207a(C4664O c4664o) {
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

    /* renamed from: d */
    public final ArrayList m9527d() {
        AbstractC3489c.m6425E("Metadata is not an auxiliary tracks map", this.f22672a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f22673b;
        byte b8 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < b8; i8++) {
            arrayList.add(Integer.valueOf(bArr[i8 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5720a.class == obj.getClass()) {
            C5720a c5720a = (C5720a) obj;
            if (this.f22672a.equals(c5720a.f22672a) && Arrays.equals(this.f22673b, c5720a.f22673b) && this.f22674c == c5720a.f22674c && this.f22675d == c5720a.f22675d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f22673b) + AbstractC0203L.m503d(527, 31, this.f22672a)) * 31) + this.f22674c) * 31) + this.f22675d;
    }

    public final String toString() {
        String sb;
        String str = this.f22672a;
        byte[] bArr = this.f22673b;
        int i8 = this.f22675d;
        if (i8 == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList m9527d = m9527d();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("track types = ");
                new C0548t(String.valueOf(',')).m1360b(sb2, m9527d.iterator());
                sb = sb2.toString();
            }
            sb = AbstractC5617G.m9303k0(bArr);
        } else if (i8 == 1) {
            sb = AbstractC5617G.m9311q(bArr);
        } else if (i8 == 23) {
            boolean z8 = bArr.length >= 4;
            int length = bArr.length;
            if (!z8) {
                throw new IllegalArgumentException(AbstractC6453h.m11105y("array too small: %s < %s", Integer.valueOf(length), 4));
            }
            sb = String.valueOf(Float.intBitsToFloat(AbstractC6437i.m11014D(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i8 == 67) {
            boolean z9 = bArr.length >= 4;
            int length2 = bArr.length;
            if (!z9) {
                throw new IllegalArgumentException(AbstractC6453h.m11105y("array too small: %s < %s", Integer.valueOf(length2), 4));
            }
            sb = String.valueOf(AbstractC6437i.m11014D(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i8 != 75) {
            if (i8 == 78) {
                sb = String.valueOf(new C5642y(bArr).m9401G());
            }
            sb = AbstractC5617G.m9303k0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return AbstractC5147m.m8444o("mdta: key=", str, ", value=", sb);
    }
}
