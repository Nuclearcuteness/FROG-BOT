package p136P7;

import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: P7.a */
/* loaded from: classes.dex */
public abstract class AbstractC3579a {

    /* renamed from: a */
    public static final byte[] f12965a;

    /* renamed from: b */
    public static final byte[] f12966b;

    static {
        C3591m c3591m = C3591m.f12992p;
        f12965a = C2792A.m5107l("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").f12993m;
        f12966b = C2792A.m5107l("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").f12993m;
    }

    /* renamed from: a */
    public static final String m6622a(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "<this>");
        AbstractC5444k.m9028h(bArr2, "map");
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            byte b8 = bArr[i8];
            int i10 = i8 + 2;
            byte b9 = bArr[i8 + 1];
            i8 += 3;
            byte b10 = bArr[i10];
            bArr3[i9] = bArr2[(b8 & 255) >> 2];
            bArr3[i9 + 1] = bArr2[((b8 & 3) << 4) | ((b9 & 255) >> 4)];
            int i11 = i9 + 3;
            bArr3[i9 + 2] = bArr2[((b9 & 15) << 2) | ((b10 & 255) >> 6)];
            i9 += 4;
            bArr3[i11] = bArr2[b10 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b11 = bArr[i8];
            bArr3[i9] = bArr2[(b11 & 255) >> 2];
            bArr3[i9 + 1] = bArr2[(b11 & 3) << 4];
            bArr3[i9 + 2] = 61;
            bArr3[i9 + 3] = 61;
        } else if (length2 == 2) {
            int i12 = i8 + 1;
            byte b12 = bArr[i8];
            byte b13 = bArr[i12];
            bArr3[i9] = bArr2[(b12 & 255) >> 2];
            bArr3[i9 + 1] = bArr2[((b12 & 3) << 4) | ((b13 & 255) >> 4)];
            bArr3[i9 + 2] = bArr2[(b13 & 15) << 2];
            bArr3[i9 + 3] = 61;
        }
        return new String(bArr3, AbstractC7034a.f28352a);
    }
}
