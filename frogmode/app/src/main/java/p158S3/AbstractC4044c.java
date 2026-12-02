package p158S3;

import android.os.Build;
import java.util.HashSet;

/* renamed from: S3.c */
/* loaded from: classes3.dex */
public abstract class AbstractC4044c implements InterfaceC4045d {

    /* renamed from: c */
    public static final HashSet f14821c = new HashSet();

    /* renamed from: a */
    public final String f14822a;

    /* renamed from: b */
    public final String f14823b;

    public AbstractC4044c(String str, String str2) {
        this.f14822a = str;
        this.f14823b = str2;
        f14821c.add(this);
    }

    /* renamed from: a */
    public abstract boolean mo7212a();

    /* renamed from: b */
    public boolean mo7213b() {
        HashSet hashSet = AbstractC4042a.f14819a;
        String str = this.f14823b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        if (!"eng".equals(str2) && !"userdebug".equals(str2)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":dev");
        return hashSet.contains(sb.toString());
    }
}
