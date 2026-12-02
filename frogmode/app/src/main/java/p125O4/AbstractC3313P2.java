package p125O4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: O4.P2 */
/* loaded from: classes3.dex */
public abstract class AbstractC3313P2 {

    /* renamed from: a */
    public static final List f11919a = AbstractC1148q.m2345h0("https://s1.watami.win/", "https://s1.piltover.li/");

    /* renamed from: b */
    public static final byte[] f11920b = {-91, 77, 56, -100, 24, 82, 125, -97, -45, -25, -16, 100, 62, 39, -19, -66};

    /* renamed from: a */
    public static String m5884a(String str, String str2, String str3, String str4) {
        if (AbstractC7056w.m12391I0(str2, "data:", false) || AbstractC7056w.m12391I0(str2, "blob:", false)) {
            return null;
        }
        if (m5886c(str2)) {
            return str2;
        }
        if (!AbstractC7056w.m12391I0(str2, "http://", false) && !AbstractC7056w.m12391I0(str2, "https://", false)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m5885b(str2));
        if (str3 != null && !AbstractC7049p.m12354c1(str3)) {
            sb.append('~');
            sb.append(m5885b(str3));
        }
        String sb2 = sb.toString();
        int length = str4.length();
        int i8 = -2128831035;
        for (int i9 = 0; i9 < length; i9++) {
            i8 = (i8 ^ str4.charAt(i9)) * 16777619;
        }
        List list = f11919a;
        int size = list.size();
        int i10 = i8 % size;
        return ((String) list.get(i10 != 0 ? (((i8 ^ size) >> 31) | 1) > 0 ? i10 : i10 + size : 0)) + sb2 + "/" + str;
    }

    /* renamed from: b */
    public static String m5885b(String str) {
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int length = bytes.length;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            byte b8 = bytes[i8];
            byte[] bArr2 = f11920b;
            bArr[i8] = (byte) (b8 ^ bArr2[i8 % bArr2.length]);
        }
        C3591m c3591m = C3591m.f12992p;
        return AbstractC7049p.m12336H1(C2792A.m5116v(bArr).mo6592b(), '=');
    }

    /* renamed from: c */
    public static boolean m5886c(String str) {
        List list = f11919a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC7056w.m12391I0(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
