package p402u2;

import android.net.Uri;
import java.util.Arrays;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;

/* renamed from: u2.B */
/* loaded from: classes3.dex */
public final class C11223B {

    /* renamed from: a */
    public final long f47674a;

    /* renamed from: b */
    public final int f47675b;

    /* renamed from: c */
    public final Uri f47676c;

    public C11223B(int i8, long j8, Uri uri) {
        this.f47674a = j8;
        this.f47675b = i8;
        this.f47676c = uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[Catch: Exception -> 0x0063, TRY_LEAVE, TryCatch #0 {Exception -> 0x0063, blocks: (B:7:0x0034, B:20:0x0082, B:25:0x008b, B:26:0x0090, B:29:0x0091, B:30:0x0096, B:31:0x0059, B:34:0x0065, B:37:0x006f), top: B:6:0x0034 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8354n0 m18436a(Uri uri, String str) {
        char c6;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = AbstractC5617G.f22445a;
        int i8 = -1;
        String[] split = str.split(",", -1);
        int length = split.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            String str3 = split[i9];
            String[] split2 = str3.split(";", i8);
            int length2 = split2.length;
            int i11 = -1;
            long j8 = -9223372036854775807L;
            int i12 = 0;
            Uri uri2 = null;
            while (i12 < length2) {
                String str4 = split2[i12];
                try {
                    String[] split3 = str4.split("=", 2);
                    String str5 = split3[0];
                    String str6 = split3[1];
                    String[] strArr = split;
                    int hashCode = str5.hashCode();
                    int i13 = length;
                    if (hashCode == 113759) {
                        if (str5.equals("seq")) {
                            c6 = 1;
                            if (c6 != 0) {
                            }
                            i12++;
                            split = strArr;
                            length = i13;
                        }
                        c6 = 65535;
                        if (c6 != 0) {
                        }
                        i12++;
                        split = strArr;
                        length = i13;
                    } else if (hashCode != 116079) {
                        if (hashCode == 1524180539 && str5.equals("rtptime")) {
                            c6 = 2;
                            if (c6 != 0) {
                                uri2 = m18437b(uri, str6);
                            } else if (c6 == 1) {
                                i11 = Integer.parseInt(str6);
                            } else {
                                if (c6 != 2) {
                                    throw C4670V.m7744b(str5, null);
                                }
                                j8 = Long.parseLong(str6);
                            }
                            i12++;
                            split = strArr;
                            length = i13;
                        }
                        c6 = 65535;
                        if (c6 != 0) {
                        }
                        i12++;
                        split = strArr;
                        length = i13;
                    } else {
                        if (str5.equals("url")) {
                            c6 = 0;
                            if (c6 != 0) {
                            }
                            i12++;
                            split = strArr;
                            length = i13;
                        }
                        c6 = 65535;
                        if (c6 != 0) {
                        }
                        i12++;
                        split = strArr;
                        length = i13;
                    }
                } catch (Exception e3) {
                    throw C4670V.m7744b(str4, e3);
                }
                throw C4670V.m7744b(str4, e3);
            }
            String[] strArr2 = split;
            int i14 = length;
            if (uri2 == null || uri2.getScheme() == null || (i11 == -1 && j8 == -9223372036854775807L)) {
                throw C4670V.m7744b(str3, null);
            }
            C11223B c11223b = new C11223B(i11, j8, uri2);
            int i15 = i10 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i15);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i10] = c11223b;
            i9++;
            i10 = i15;
            split = strArr2;
            length = i14;
            i8 = -1;
        }
        return AbstractC8318Q.m13920n(i10, objArr);
    }

    /* renamed from: b */
    public static Uri m18437b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        AbstractC3489c.m6489z(scheme.equals("rtsp"));
        Uri parse = Uri.parse(str);
        if (parse.isAbsolute()) {
            return parse;
        }
        Uri parse2 = Uri.parse("rtsp://" + str);
        String uri2 = uri.toString();
        String host = parse2.getHost();
        host.getClass();
        return host.equals(uri.getHost()) ? parse2 : uri2.endsWith("/") ? AbstractC5619b.m9326F(uri2, str) : AbstractC5619b.m9326F(uri2.concat("/"), str);
    }
}
