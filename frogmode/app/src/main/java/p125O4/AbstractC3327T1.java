package p125O4;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Set;
import p011B2.C0320d;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: O4.T1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3327T1 {

    /* renamed from: a */
    public static final Set f11965a = AbstractC1130L.m2244W("range", "if-range", "if-none-match", "if-modified-since");

    /* renamed from: a */
    public static final C0320d m5897a(InputStream inputStream, byte[] bArr) {
        if (bArr.length > 1048576) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(1048576, bArr.length + 8192));
        byteArrayOutputStream.write(bArr);
        byte[] bArr2 = new byte[8192];
        while (byteArrayOutputStream.size() <= 1048576) {
            int read = inputStream.read(bArr2, 0, Math.min(8192, 1048577 - byteArrayOutputStream.size()));
            if (read == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
                return new C0320d(byteArray, true, 3);
            }
            if (read != 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            }
        }
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        AbstractC5444k.m9027g(byteArray2, "toByteArray(...)");
        return new C0320d(byteArray2, false, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        return null;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m5898b(BufferedInputStream bufferedInputStream) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = bufferedInputStream.read();
            if (read == -1) {
                if (sb.length() <= 0) {
                    sb = null;
                }
                if (sb != null) {
                    return sb.toString();
                }
            } else {
                if (read == 10) {
                    String sb2 = sb.toString();
                    AbstractC5444k.m9027g(sb2, "toString(...)");
                    return AbstractC7049p.m12364m1(sb2, "\r");
                }
                if (sb.length() > 8192) {
                    break;
                }
                sb.append((char) read);
            }
        }
    }
}
