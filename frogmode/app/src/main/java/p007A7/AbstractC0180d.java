package p007A7;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p136P7.C3588j;
import p136P7.C3591m;
import p195W6.AbstractC5444k;

/* renamed from: A7.d */
/* loaded from: classes3.dex */
public abstract class AbstractC0180d {

    /* renamed from: a */
    public static final /* synthetic */ int f640a = 0;

    static {
        Charset charset = StandardCharsets.US_ASCII;
    }

    /* renamed from: a */
    public static ArrayList m460a(C3591m c3591m, String str) {
        AbstractC5444k.m9028h(str, "hostname");
        AbstractC5444k.m9028h(c3591m, "byteString");
        ArrayList arrayList = new ArrayList();
        C3588j c3588j = new C3588j();
        c3588j.m6654W(c3591m);
        c3588j.m6647O();
        short m6647O = c3588j.m6647O();
        if (((m6647O & 65535) >> 15) == 0) {
            throw new IllegalArgumentException("not a response");
        }
        int i8 = m6647O & 15;
        if (i8 == 2) {
            throw new UnknownHostException(str.concat(": SERVFAIL"));
        }
        if (i8 == 3) {
            throw new UnknownHostException(str.concat(": NXDOMAIN"));
        }
        int m6647O2 = c3588j.m6647O() & 65535;
        int m6647O3 = c3588j.m6647O() & 65535;
        c3588j.m6647O();
        c3588j.m6647O();
        for (int i9 = 0; i9 < m6647O2; i9++) {
            byte m6674z = c3588j.m6674z();
            if (m6674z < 0) {
                c3588j.m6650S(1L);
            } else {
                while (m6674z > 0) {
                    c3588j.m6650S(m6674z);
                    m6674z = c3588j.m6674z();
                }
            }
            c3588j.m6647O();
            c3588j.m6647O();
        }
        for (int i10 = 0; i10 < m6647O3; i10++) {
            byte m6674z2 = c3588j.m6674z();
            if (m6674z2 < 0) {
                c3588j.m6650S(1L);
            } else {
                while (m6674z2 > 0) {
                    c3588j.m6650S(m6674z2);
                    m6674z2 = c3588j.m6674z();
                }
            }
            int m6647O4 = c3588j.m6647O() & 65535;
            c3588j.m6647O();
            c3588j.m6645J();
            int m6647O5 = c3588j.m6647O() & 65535;
            if (m6647O4 == 1 || m6647O4 == 28) {
                byte[] bArr = new byte[m6647O5];
                c3588j.m6672t(bArr, 0, m6647O5);
                InetAddress byAddress = InetAddress.getByAddress(bArr);
                AbstractC5444k.m9027g(byAddress, "getByAddress(bytes)");
                arrayList.add(byAddress);
            } else {
                c3588j.m6650S(m6647O5);
            }
        }
        return arrayList;
    }
}
