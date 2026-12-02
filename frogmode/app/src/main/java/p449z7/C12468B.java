package p449z7;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7056w;

/* renamed from: z7.B */
/* loaded from: classes.dex */
public final class C12468B {

    /* renamed from: d */
    public static final Pattern f52508d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: e */
    public static final Pattern f52509e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    public final String f52510a;

    /* renamed from: b */
    public final String f52511b;

    /* renamed from: c */
    public final String[] f52512c;

    public C12468B(String str, String str2, String[] strArr) {
        this.f52510a = str;
        this.f52511b = str2;
        this.f52512c = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Charset m19704a(Charset charset) {
        String str;
        String[] strArr = this.f52512c;
        int i8 = 0;
        int m9606z = AbstractC5779a.m9606z(0, strArr.length - 1, 2);
        if (m9606z >= 0) {
            while (!AbstractC7056w.m12384B0(strArr[i8], "charset", true)) {
                if (i8 != m9606z) {
                    i8 += 2;
                }
            }
            str = strArr[i8 + 1];
            if (str != null) {
                return charset;
            }
            try {
                return Charset.forName(str);
            } catch (IllegalArgumentException unused) {
                return charset;
            }
        }
        str = null;
        if (str != null) {
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C12468B) && AbstractC5444k.m9023c(((C12468B) obj).f52510a, this.f52510a);
    }

    public final int hashCode() {
        return this.f52510a.hashCode();
    }

    public final String toString() {
        return this.f52510a;
    }
}
