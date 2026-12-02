package p369q1;

import android.util.Base64;
import java.util.List;

/* renamed from: q1.d */
/* loaded from: classes.dex */
public final class C10679d {

    /* renamed from: a */
    public final String f45493a;

    /* renamed from: b */
    public final String f45494b;

    /* renamed from: c */
    public final String f45495c;

    /* renamed from: d */
    public final List f45496d;

    /* renamed from: e */
    public final String f45497e;

    public C10679d(String str, String str2, String str3, List list) {
        str.getClass();
        this.f45493a = str;
        str2.getClass();
        this.f45494b = str2;
        this.f45495c = str3;
        list.getClass();
        this.f45496d = list;
        this.f45497e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f45493a + ", mProviderPackage: " + this.f45494b + ", mQuery: " + this.f45495c + ", mCertificates:");
        int i8 = 0;
        while (true) {
            List list = this.f45496d;
            if (i8 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i8);
            for (int i9 = 0; i9 < list2.size(); i9++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i9), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i8++;
        }
    }
}
