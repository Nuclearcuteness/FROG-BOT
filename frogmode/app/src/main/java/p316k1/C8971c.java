package p316k1;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: k1.c */
/* loaded from: classes3.dex */
public final class C8971c {

    /* renamed from: a */
    public final String f37555a;

    /* renamed from: b */
    public final HashMap f37556b = new HashMap();

    public C8971c(String str) {
        this.f37555a = str;
    }

    /* renamed from: a */
    public static boolean m15047a(String str, String str2) {
        String m10283a = FileProvider.m10283a(str);
        String m10283a2 = FileProvider.m10283a(str2);
        if (m10283a.equals(m10283a2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m10283a2);
        sb.append('/');
        return m10283a.startsWith(sb.toString());
    }

    /* renamed from: b */
    public final File m15048b(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = (File) this.f37556b.get(decode);
        if (file == null) {
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (m15047a(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
        }
    }
}
