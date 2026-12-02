package p320k5;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.LinkedHashSet;
import p041E6.C0916o;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p300i5.C8077d6;
import p442z0.AbstractC12295c;

/* renamed from: k5.D0 */
/* loaded from: classes3.dex */
public abstract class AbstractC9022D0 {

    /* renamed from: a */
    public static final C0916o f37761a = AbstractC12295c.m19507B(new C6365P(22));

    /* renamed from: a */
    public static final String m15129a(File file) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read < 0) {
                    bufferedInputStream.close();
                    byte[] digest = messageDigest.digest();
                    AbstractC5444k.m9027g(digest, "digest(...)");
                    return AbstractC1145n.m2280n0(digest, "", new C8077d6(23), 30);
                }
                messageDigest.update(bArr, 0, read);
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static final LinkedHashSet m15130b(PackageInfo packageInfo) {
        Signature[] signatureArr;
        SigningInfo signingInfo;
        if (Build.VERSION.SDK_INT >= 28) {
            signingInfo = packageInfo.signingInfo;
            signatureArr = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            if (signatureArr == null) {
                signatureArr = new Signature[0];
            }
        } else {
            signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                signatureArr = new Signature[0];
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Signature signature : signatureArr) {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
            AbstractC5444k.m9027g(digest, "digest(...)");
            linkedHashSet.add(AbstractC1145n.m2280n0(digest, "", new C8077d6(22), 30));
        }
        return linkedHashSet;
    }
}
