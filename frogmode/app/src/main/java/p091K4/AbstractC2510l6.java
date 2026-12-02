package p091K4;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p161S6.AbstractC4212d;
import p161S6.C4209a;
import p161S6.C4211c;
import p161S6.EnumC4210b;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6901l;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p311j5.AbstractC8939a;
import p349o.AbstractC10303E;

/* renamed from: K4.l6 */
/* loaded from: classes3.dex */
public abstract class AbstractC2510l6 {

    /* renamed from: a */
    public static final List f9064a = AbstractC1148q.m2345h0('`', '%', '-', '+', '*', '$', '!', '_', '^', '=');

    /* renamed from: b */
    public static final C7047n f9065b = new C7047n("_juicycodes\\(([\\s\\S]*?)\\);?");

    /* renamed from: c */
    public static final C7047n f9066c = new C7047n("\"([^\"]*)\"");

    /* renamed from: a */
    public static void m4738a(String str) {
        String str2;
        String str3;
        int m12351Z0;
        int m12351Z02;
        AbstractC5444k.m9028h(str, "decodedJs");
        C7045l m12323b = AbstractC8939a.m14907a("\"file\"\\s*:\\s*\"((?:\\\\.|[^\"])*?\\.m3u8)\"").m12323b(str, 0);
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            throw new IllegalStateException("JuicyCodes config carries no HLS url");
        }
        AbstractC7056w.m12388F0(str2, "\\/", "/", false);
        int m12352a1 = AbstractC7049p.m12352a1(str, "\"labels\"", 0, false, 6);
        String str4 = "";
        if (m12352a1 >= 0 && (m12351Z0 = AbstractC7049p.m12351Z0(str, '{', m12352a1, 4)) >= 0 && (m12351Z02 = AbstractC7049p.m12351Z0(str, '}', m12351Z0, 4)) >= 0) {
            str4 = str.substring(m12351Z0 + 1, m12351Z02);
            AbstractC5444k.m9027g(str4, "substring(...)");
        }
        C6892c m12321c = C7047n.m12321c(AbstractC8939a.m14907a("\"(\\d+)\"\\s*:\\s*\"((?:\\\\.|[^\"])*)\""), str4);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6901l c6901l = new C6901l(m12321c);
        while (c6901l.hasNext()) {
            C7045l c7045l = (C7045l) c6901l.next();
            linkedHashMap.put(((C1127I) c7045l.m12317a()).get(1), ((C1127I) c7045l.m12317a()).get(2));
        }
        Pattern compile = Pattern.compile("\"title\"\\s*:\\s*\"((?:\\\\.|[^\"])*)\"");
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k != null) {
        }
        C7045l m12323b2 = AbstractC8939a.m14907a("\"kind\"\\s*:\\s*\"thumbnails\"\\s*,\\s*\"file\"\\s*:\\s*\"((?:\\\\.|[^\"])*)\"").m12323b(str, 0);
        if (m12323b2 == null || (str3 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null) {
            return;
        }
        AbstractC7056w.m12388F0(str3, "\\/", "/", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0200, code lost:
    
        r23 = r9;
        r15 = r15 + 1;
        r18 = (r18 << 6) | r14;
        r14 = r5 + 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x020c, code lost:
    
        if (r14 < 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x020e, code lost:
    
        r7[r3] = (byte) (r18 >>> r14);
        r18 = r18 & ((r17 << r14) - 1);
        r5 = r5 - 2;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0229, code lost:
    
        r5 = r14;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4739b(String str) {
        int i8;
        int i9;
        int i10;
        byte[] bArr;
        int i11;
        boolean z8;
        int i12;
        int i13;
        if (str.length() <= 3) {
            throw new IllegalArgumentException("JuicyCodes blob too short");
        }
        int length = str.length();
        String substring = str.substring(length - (3 > length ? length : 3));
        AbstractC5444k.m9027g(substring, "substring(...)");
        ArrayList arrayList = new ArrayList(substring.length());
        for (int i14 = 0; i14 < substring.length(); i14++) {
            arrayList.add(String.valueOf(substring.charAt(i14) - 'd'));
        }
        int i15 = 0;
        int parseInt = Integer.parseInt(AbstractC1147p.m2306R0(arrayList, "", null, null, 0, null, null, 62));
        String m12389G0 = AbstractC7056w.m12389G0(AbstractC7056w.m12389G0(AbstractC7049p.m12344S0(3, str), '_', '+'), '-', '/');
        String substring2 = "===".substring((m12389G0.length() + 3) % 4);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        String concat = m12389G0.concat(substring2);
        C4209a c4209a = C4211c.f15789c;
        int length2 = concat.length();
        c4209a.getClass();
        AbstractC5779a.m9593k(0, length2, concat.length());
        String substring3 = concat.substring(0, length2);
        AbstractC5444k.m9027g(substring3, "substring(...)");
        byte[] bytes = substring3.getBytes(AbstractC7034a.f28354c);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int length3 = bytes.length;
        AbstractC5779a.m9593k(0, length3, bytes.length);
        boolean z9 = c4209a.f15791b;
        if (length3 == 0) {
            i8 = 1;
        } else {
            if (length3 == 1) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(length3, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
            }
            if (z9) {
                i10 = length3;
                int i16 = 0;
                while (true) {
                    i8 = 1;
                    if (i16 >= length3) {
                        break;
                    }
                    int i17 = AbstractC4212d.f15792a[bytes[i16] & 255];
                    if (i17 < 0) {
                        if (i17 == -2) {
                            i10 -= length3 - i16;
                            break;
                        }
                        i10--;
                    }
                    i16++;
                }
            } else {
                i8 = 1;
                if (bytes[length3 - 1] == 61) {
                    i10 = length3 - 1;
                    if (bytes[length3 - 2] == 61) {
                        i10 = length3 - 2;
                    }
                } else {
                    i9 = length3;
                    i15 = (int) ((i9 * 6) / 8);
                }
            }
            i9 = i10;
            i15 = (int) ((i9 * 6) / 8);
        }
        byte[] bArr2 = new byte[i15];
        int[] iArr = c4209a.f15790a ? AbstractC4212d.f15793b : AbstractC4212d.f15792a;
        int i18 = -8;
        int i19 = 0;
        int i20 = -8;
        int i21 = 0;
        int i22 = 0;
        loop1: while (true) {
            while (true) {
                if (i21 >= length3) {
                    bArr = bytes;
                    i11 = parseInt;
                    z8 = false;
                    break loop1;
                }
                if (i20 != i18 || (i13 = i21 + 3) >= length3) {
                    bArr = bytes;
                } else {
                    bArr = bytes;
                    int i23 = i21 + 4;
                    int i24 = (iArr[bArr[i21] & 255] << 18) | (iArr[bArr[i21 + 1] & 255] << 12) | (iArr[bArr[i21 + 2] & 255] << 6) | iArr[bArr[i13] & 255];
                    if (i24 >= 0) {
                        bArr2[i19] = (byte) (i24 >> 16);
                        int i25 = i19 + 2;
                        bArr2[i19 + 1] = (byte) (i24 >> 8);
                        i19 += 3;
                        bArr2[i25] = (byte) i24;
                        bytes = bArr;
                        i21 = i23;
                        i18 = -8;
                    }
                }
                int i26 = bArr[i21] & 255;
                int i27 = iArr[i26];
                if (i27 >= 0) {
                    break;
                }
                i11 = parseInt;
                if (i27 == -2) {
                    if (i20 == -8) {
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(i21, "Redundant pad character at index "));
                    }
                    if (i20 == -6) {
                        EnumC4210b[] enumC4210bArr = EnumC4210b.f15788m;
                    } else if (i20 == -4) {
                        EnumC4210b[] enumC4210bArr2 = EnumC4210b.f15788m;
                        i21++;
                        if (z9) {
                            while (i21 < length3) {
                                if (AbstractC4212d.f15792a[bArr[i21] & 255] != -1) {
                                    break;
                                }
                                i21++;
                            }
                        }
                        if (i21 == length3 || bArr[i21] != 61) {
                            throw new IllegalArgumentException(AbstractC10303E.m16467u(i21, "Missing one pad character at index "));
                        }
                    } else if (i20 != -2) {
                        throw new IllegalStateException("Unreachable");
                    }
                    i21++;
                    z8 = true;
                } else {
                    if (!z9) {
                        StringBuilder sb = new StringBuilder("Invalid symbol '");
                        sb.append((char) i26);
                        sb.append("'(");
                        AbstractC3487a.m6356w(8);
                        String num = Integer.toString(i26, 8);
                        AbstractC5444k.m9027g(num, "toString(...)");
                        sb.append(num);
                        sb.append(") at index ");
                        sb.append(i21);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    i21++;
                    parseInt = i11;
                    bytes = bArr;
                    i18 = -8;
                }
            }
            parseInt = i12;
            bytes = bArr;
            i18 = -8;
        }
        if (i20 == -2) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        if (i20 != -8 && !z8) {
            EnumC4210b[] enumC4210bArr3 = EnumC4210b.f15788m;
            throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
        }
        if (i22 != 0) {
            throw new IllegalArgumentException("The pad bits must be zeros");
        }
        if (z9) {
            while (i21 < length3) {
                if (AbstractC4212d.f15792a[bArr[i21] & 255] != -1) {
                    break;
                }
                i21++;
            }
        }
        if (i21 < length3) {
            int i28 = bArr[i21] & 255;
            StringBuilder sb2 = new StringBuilder("Symbol '");
            sb2.append((char) i28);
            sb2.append("'(");
            AbstractC3487a.m6356w(8);
            String num2 = Integer.toString(i28, 8);
            AbstractC5444k.m9027g(num2, "toString(...)");
            sb2.append(num2);
            sb2.append(") at index ");
            throw new IllegalArgumentException(AbstractC0203L.m514o(sb2, i21 - 1, " is prohibited after the pad character"));
        }
        if (i19 != i15) {
            throw new IllegalStateException("Check failed.");
        }
        String str2 = new String(bArr2, AbstractC7034a.f28354c);
        StringBuilder sb3 = new StringBuilder(str2.length());
        for (int i29 = 0; i29 < str2.length(); i29++) {
            char charAt = str2.charAt(i29);
            int indexOf = f9064a.indexOf(Character.valueOf(charAt));
            if (indexOf < 0) {
                throw new IllegalArgumentException(("Unexpected JuicyCodes symbol: " + charAt).toString());
            }
            sb3.append(indexOf);
        }
        String sb4 = sb3.toString();
        if (sb4.length() % 4 != 0) {
            throw new IllegalArgumentException("JuicyCodes digit stream is misaligned");
        }
        StringBuilder sb5 = new StringBuilder(sb4.length() / 4);
        int i30 = 0;
        while (i30 < sb4.length()) {
            int i31 = i30 + 4;
            String substring4 = sb4.substring(i30, i31);
            AbstractC5444k.m9027g(substring4, "substring(...)");
            sb5.append((char) ((Integer.parseInt(substring4) % 1000) - i11));
            i30 = i31;
        }
        return sb5.toString();
    }

    /* renamed from: c */
    public static String m4740c(String str) {
        String str2;
        C7045l m12323b = f9065b.m12323b(str, 0);
        if (m12323b != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
            List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(f9066c, str2), new C2394d2(17)));
            if (m12199B0.isEmpty()) {
                m12199B0 = null;
            }
            if (m12199B0 != null) {
                return AbstractC1147p.m2306R0(m12199B0, "", null, null, 0, null, null, 62);
            }
        }
        return null;
    }
}
