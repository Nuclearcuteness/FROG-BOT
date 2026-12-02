package p072I2;

import java.util.ArrayList;
import p172U1.C4670V;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5734o;

/* renamed from: I2.e */
/* loaded from: classes3.dex */
public final class C1733e {

    /* renamed from: a */
    public final ArrayList f6185a;

    /* renamed from: b */
    public final int f6186b;

    /* renamed from: c */
    public final int f6187c;

    /* renamed from: d */
    public final int f6188d;

    /* renamed from: e */
    public final int f6189e;

    /* renamed from: f */
    public final int f6190f;

    /* renamed from: g */
    public final int f6191g;

    /* renamed from: h */
    public final int f6192h;

    /* renamed from: i */
    public final int f6193i;

    /* renamed from: j */
    public final int f6194j;

    /* renamed from: k */
    public final float f6195k;

    /* renamed from: l */
    public final String f6196l;

    public C1733e(ArrayList arrayList, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f8, String str) {
        this.f6185a = arrayList;
        this.f6186b = i8;
        this.f6187c = i9;
        this.f6188d = i10;
        this.f6189e = i11;
        this.f6190f = i12;
        this.f6191g = i13;
        this.f6192h = i14;
        this.f6193i = i15;
        this.f6194j = i16;
        this.f6195k = f8;
        this.f6196l = str;
    }

    /* renamed from: a */
    public static C1733e m3817a(C5642y c5642y) {
        String str;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f8;
        try {
            c5642y.m9409O(4);
            int m9396B = (c5642y.m9396B() & 3) + 1;
            if (m9396B == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int m9396B2 = c5642y.m9396B() & 31;
            for (int i16 = 0; i16 < m9396B2; i16++) {
                int m9402H = c5642y.m9402H();
                int i17 = c5642y.f22536b;
                c5642y.m9409O(m9402H);
                byte[] bArr = c5642y.f22535a;
                byte[] bArr2 = AbstractC5623f.f22470a;
                byte[] bArr3 = new byte[m9402H + 4];
                System.arraycopy(AbstractC5623f.f22470a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i17, bArr3, 4, m9402H);
                arrayList.add(bArr3);
            }
            int m9396B3 = c5642y.m9396B();
            for (int i18 = 0; i18 < m9396B3; i18++) {
                int m9402H2 = c5642y.m9402H();
                int i19 = c5642y.f22536b;
                c5642y.m9409O(m9402H2);
                byte[] bArr4 = c5642y.f22535a;
                byte[] bArr5 = AbstractC5623f.f22470a;
                byte[] bArr6 = new byte[m9402H2 + 4];
                System.arraycopy(AbstractC5623f.f22470a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i19, bArr6, 4, m9402H2);
                arrayList.add(bArr6);
            }
            if (m9396B2 > 0) {
                C5734o m9542j = AbstractC5735p.m9542j((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i20 = m9542j.f22725e;
                int i21 = m9542j.f22726f;
                int i22 = m9542j.f22728h + 8;
                int i23 = m9542j.f22729i + 8;
                int i24 = m9542j.f22736p;
                int i25 = m9542j.f22737q;
                int i26 = m9542j.f22738r;
                int i27 = m9542j.f22739s;
                float f9 = m9542j.f22727g;
                str = AbstractC5623f.m9366a(m9542j.f22721a, m9542j.f22722b, m9542j.f22723c);
                i13 = i25;
                i14 = i26;
                i15 = i27;
                f8 = f9;
                i9 = i21;
                i10 = i22;
                i11 = i23;
                i12 = i24;
                i8 = i20;
            } else {
                str = null;
                i8 = -1;
                i9 = -1;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f8 = 1.0f;
            }
            return new C1733e(arrayList, m9396B, i8, i9, i10, i11, i12, i13, i14, i15, f8, str);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw C4670V.m7743a(e3, "Error parsing AVC config");
        }
    }
}
