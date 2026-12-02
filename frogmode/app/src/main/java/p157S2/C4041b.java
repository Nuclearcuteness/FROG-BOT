package p157S2;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import p072I2.C1726K;
import p148R2.C3752a;
import p165T2.C4484a;
import p172U1.C4667S;
import p181V1.AbstractC4881d;
import p199X1.C5642y;

/* renamed from: S2.b */
/* loaded from: classes3.dex */
public final class C4041b extends AbstractC4881d {

    /* renamed from: l */
    public final /* synthetic */ int f14818l;

    /* renamed from: e0 */
    public static C4484a m7210e0(C5642y c5642y) {
        String m9429w = c5642y.m9429w();
        m9429w.getClass();
        String m9429w2 = c5642y.m9429w();
        m9429w2.getClass();
        return new C4484a(m9429w, m9429w2, c5642y.m9428v(), c5642y.m9428v(), Arrays.copyOfRange(c5642y.f22535a, c5642y.f22536b, c5642y.f22537c));
    }

    @Override // p181V1.AbstractC4881d
    /* renamed from: n */
    public final C4667S mo7211n(C3752a c3752a, ByteBuffer byteBuffer) {
        switch (this.f14818l) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                C1726K c1726k = new C1726K(byteBuffer.limit(), byteBuffer.array());
                int i8 = 12;
                c1726k.m3787t(12);
                int m3773f = (c1726k.m3773f() + c1726k.m3776i(12)) - 4;
                c1726k.m3787t(44);
                c1726k.m3788u(c1726k.m3776i(12));
                c1726k.m3787t(16);
                ArrayList arrayList = new ArrayList();
                while (c1726k.m3773f() < m3773f) {
                    c1726k.m3787t(48);
                    int m3776i = c1726k.m3776i(8);
                    c1726k.m3787t(4);
                    int m3773f2 = c1726k.m3773f() + c1726k.m3776i(i8);
                    String str = null;
                    String str2 = null;
                    while (c1726k.m3773f() < m3773f2) {
                        int m3776i2 = c1726k.m3776i(8);
                        int m3776i3 = c1726k.m3776i(8);
                        int m3773f3 = c1726k.m3773f() + m3776i3;
                        if (m3776i2 == 2) {
                            int m3776i4 = c1726k.m3776i(16);
                            c1726k.m3787t(8);
                            if (m3776i4 == 3) {
                                while (c1726k.m3773f() < m3773f3) {
                                    int m3776i5 = c1726k.m3776i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[m3776i5];
                                    c1726k.m3779l(m3776i5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int m3776i6 = c1726k.m3776i(8);
                                    for (int i9 = 0; i9 < m3776i6; i9++) {
                                        c1726k.m3788u(c1726k.m3776i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (m3776i2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[m3776i3];
                            c1726k.m3779l(m3776i3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        c1726k.m3784q(m3773f3 * 8);
                    }
                    c1726k.m3784q(m3773f2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new C4040a(m3776i, str.concat(str2)));
                    }
                    i8 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new C4667S(arrayList);
            default:
                return new C4667S(m7210e0(new C5642y(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
