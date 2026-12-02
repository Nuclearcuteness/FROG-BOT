package p246c3;

import p072I2.C1723H;
import p129P.AbstractC3489c;
import p199X1.AbstractC5622e;

/* renamed from: c3.r */
/* loaded from: classes3.dex */
public final class C6488r {

    /* renamed from: a */
    public final boolean f26183a;

    /* renamed from: b */
    public final String f26184b;

    /* renamed from: c */
    public final C1723H f26185c;

    /* renamed from: d */
    public final int f26186d;

    /* renamed from: e */
    public final byte[] f26187e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (r7.equals("cbc1") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6488r(boolean z8, String str, int i8, byte[] bArr, int i9, int i10, byte[] bArr2) {
        int i11 = 2;
        char c6 = 0;
        AbstractC3489c.m6489z((i8 == 0) ^ (bArr2 == null));
        this.f26183a = z8;
        this.f26184b = str;
        this.f26186d = i8;
        this.f26187e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    break;
                case 3046671:
                    if (str.equals("cbcs")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3049879:
                    if (str.equals("cenc")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3049895:
                    if (str.equals("cens")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                case 1:
                    break;
                default:
                    AbstractC5622e.m9364k("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                case 2:
                case 3:
                    i11 = 1;
                    break;
            }
            this.f26185c = new C1723H(i11, i9, i10, bArr);
        }
        i11 = 1;
        this.f26185c = new C1723H(i11, i9, i10, bArr);
    }
}
