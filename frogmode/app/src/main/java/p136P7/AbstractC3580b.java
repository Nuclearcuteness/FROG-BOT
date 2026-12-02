package p136P7;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Logger;
import p008B.AbstractC0203L;
import p144Q7.AbstractC3706b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;

/* renamed from: P7.b */
/* loaded from: classes.dex */
public abstract class AbstractC3580b {

    /* renamed from: a */
    public static final C3586h f12967a = new C3586h();

    /* renamed from: a */
    public static final boolean m6623a(int i8, int i9, int i10, byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "a");
        AbstractC5444k.m9028h(bArr2, "b");
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i8] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final C3567C m6624b(InterfaceC3573I interfaceC3573I) {
        AbstractC5444k.m9028h(interfaceC3573I, "<this>");
        return new C3567C(interfaceC3573I);
    }

    /* renamed from: c */
    public static final C3569E m6625c(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(interfaceC3575K, "<this>");
        return new C3569E(interfaceC3575K);
    }

    /* renamed from: d */
    public static void m6626d(long j8, C3588j c3588j, int i8, ArrayList arrayList, int i9, int i10, ArrayList arrayList2) {
        int i11;
        int i12;
        ArrayList arrayList3;
        long j9;
        int i13;
        int i14 = i8;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i9 >= i10) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i15 = i9; i15 < i10; i15++) {
            if (((C3591m) arrayList4.get(i15)).mo6594e() < i14) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C3591m c3591m = (C3591m) arrayList.get(i9);
        C3591m c3591m2 = (C3591m) arrayList4.get(i10 - 1);
        if (i14 == c3591m.mo6594e()) {
            int intValue = ((Number) arrayList5.get(i9)).intValue();
            int i16 = i9 + 1;
            C3591m c3591m3 = (C3591m) arrayList4.get(i16);
            i11 = i16;
            i12 = intValue;
            c3591m = c3591m3;
        } else {
            i11 = i9;
            i12 = -1;
        }
        if (c3591m.mo6598j(i14) == c3591m2.mo6598j(i14)) {
            int min = Math.min(c3591m.mo6594e(), c3591m2.mo6594e());
            int i17 = 0;
            for (int i18 = i14; i18 < min && c3591m.mo6598j(i18) == c3591m2.mo6598j(i18); i18++) {
                i17++;
            }
            long j10 = 4;
            long j11 = (c3588j.f12991n / j10) + j8 + 2 + i17 + 1;
            c3588j.m6662c0(-i17);
            c3588j.m6662c0(i12);
            int i19 = i14 + i17;
            while (i14 < i19) {
                c3588j.m6662c0(c3591m.mo6598j(i14) & 255);
                i14++;
            }
            if (i11 + 1 == i10) {
                if (i19 != ((C3591m) arrayList4.get(i11)).mo6594e()) {
                    throw new IllegalStateException("Check failed.");
                }
                c3588j.m6662c0(((Number) arrayList5.get(i11)).intValue());
                return;
            } else {
                C3588j c3588j2 = new C3588j();
                c3588j.m6662c0(((int) ((c3588j2.f12991n / j10) + j11)) * (-1));
                m6626d(j11, c3588j2, i19, arrayList4, i11, i10, arrayList5);
                c3588j.m6656Y(c3588j2);
                return;
            }
        }
        int i20 = 1;
        for (int i21 = i11 + 1; i21 < i10; i21++) {
            if (((C3591m) arrayList4.get(i21 - 1)).mo6598j(i14) != ((C3591m) arrayList4.get(i21)).mo6598j(i14)) {
                i20++;
            }
        }
        long j12 = 4;
        long j13 = (c3588j.f12991n / j12) + j8 + 2 + (i20 * 2);
        c3588j.m6662c0(i20);
        c3588j.m6662c0(i12);
        for (int i22 = i11; i22 < i10; i22++) {
            int mo6598j = ((C3591m) arrayList4.get(i22)).mo6598j(i14);
            if (i22 == i11 || mo6598j != ((C3591m) arrayList4.get(i22 - 1)).mo6598j(i14)) {
                c3588j.m6662c0(mo6598j & 255);
            }
        }
        C3588j c3588j3 = new C3588j();
        int i23 = i11;
        while (i23 < i10) {
            byte mo6598j2 = ((C3591m) arrayList4.get(i23)).mo6598j(i14);
            int i24 = i23 + 1;
            int i25 = i24;
            while (true) {
                if (i25 >= i10) {
                    i25 = i10;
                    break;
                } else if (mo6598j2 != ((C3591m) arrayList4.get(i25)).mo6598j(i14)) {
                    break;
                } else {
                    i25++;
                }
            }
            if (i24 == i25 && i14 + 1 == ((C3591m) arrayList4.get(i23)).mo6594e()) {
                c3588j.m6662c0(((Number) arrayList5.get(i23)).intValue());
                arrayList3 = arrayList5;
                j9 = j13;
                i13 = i25;
            } else {
                c3588j.m6662c0(((int) ((c3588j3.f12991n / j12) + j13)) * (-1));
                arrayList3 = arrayList5;
                j9 = j13;
                i13 = i25;
                m6626d(j9, c3588j3, i14 + 1, arrayList, i23, i13, arrayList3);
                arrayList4 = arrayList;
            }
            j13 = j9;
            i23 = i13;
            arrayList5 = arrayList3;
        }
        c3588j.m6656Y(c3588j3);
    }

    /* renamed from: e */
    public static final void m6627e(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            StringBuilder m8449t = AbstractC5147m.m8449t(j8, "size=", " offset=");
            m8449t.append(j9);
            m8449t.append(" byteCount=");
            m8449t.append(j10);
            throw new ArrayIndexOutOfBoundsException(m8449t.toString());
        }
    }

    /* renamed from: f */
    public static final boolean m6628f(AssertionError assertionError) {
        Logger logger = AbstractC3603y.f13024a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? AbstractC7049p.m12340O0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final C3582d m6629g(Socket socket) {
        Logger logger = AbstractC3603y.f13024a;
        C3574J c3574j = new C3574J(socket);
        OutputStream outputStream = socket.getOutputStream();
        AbstractC5444k.m9027g(outputStream, "getOutputStream(...)");
        return new C3582d(c3574j, 0, new C3582d(outputStream, 1, c3574j));
    }

    /* renamed from: h */
    public static C3582d m6630h(File file) {
        Logger logger = AbstractC3603y.f13024a;
        AbstractC5444k.m9028h(file, "<this>");
        return new C3582d(new FileOutputStream(file, false), 1, new C3577M());
    }

    /* renamed from: i */
    public static long m6631i(String str) {
        int i8;
        int length = str.length();
        AbstractC5444k.m9028h(str, "<this>");
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(length, 0, "endIndex < beginIndex: ", " < ").toString());
        }
        if (length > str.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("endIndex > string.length: ", length, " > ");
            m16470x.append(str.length());
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        long j8 = 0;
        int i9 = 0;
        while (i9 < length) {
            char charAt = str.charAt(i9);
            if (charAt < 128) {
                j8++;
            } else {
                if (charAt < 2048) {
                    i8 = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i8 = 3;
                } else {
                    int i10 = i9 + 1;
                    char charAt2 = i10 < length ? str.charAt(i10) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j8++;
                        i9 = i10;
                    } else {
                        j8 += 4;
                        i9 += 2;
                    }
                }
                j8 += i8;
            }
            i9++;
        }
        return j8;
    }

    /* renamed from: j */
    public static final C3583e m6632j(File file) {
        Logger logger = AbstractC3603y.f13024a;
        AbstractC5444k.m9028h(file, "<this>");
        return new C3583e(new FileInputStream(file), C3577M.f12957d);
    }

    /* renamed from: k */
    public static final C3583e m6633k(InputStream inputStream) {
        Logger logger = AbstractC3603y.f13024a;
        AbstractC5444k.m9028h(inputStream, "<this>");
        return new C3583e(inputStream, new C3577M());
    }

    /* renamed from: l */
    public static final C3583e m6634l(Socket socket) {
        Logger logger = AbstractC3603y.f13024a;
        C3574J c3574j = new C3574J(socket);
        InputStream inputStream = socket.getInputStream();
        AbstractC5444k.m9027g(inputStream, "getInputStream(...)");
        return new C3583e(c3574j, new C3583e(inputStream, c3574j));
    }

    /* renamed from: m */
    public static final String m6635m(int i8) {
        int i9 = 0;
        if (i8 == 0) {
            return "0";
        }
        char[] cArr = AbstractC3706b.f13432a;
        char[] cArr2 = {cArr[(i8 >> 28) & 15], cArr[(i8 >> 24) & 15], cArr[(i8 >> 20) & 15], cArr[(i8 >> 16) & 15], cArr[(i8 >> 12) & 15], cArr[(i8 >> 8) & 15], cArr[(i8 >> 4) & 15], cArr[i8 & 15]};
        while (i9 < 8 && cArr2[i9] == '0') {
            i9++;
        }
        return AbstractC7056w.m12396y0(cArr2, i9, 8);
    }
}
