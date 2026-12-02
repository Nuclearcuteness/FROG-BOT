package p039E4;

import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.List;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p414v7.C11589d0;
import p423w7.C11862s;

/* renamed from: E4.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC0832e0 {

    /* renamed from: a */
    public static final C11862s f2984a = AbstractC10102f.m16041H(new C0340b(4));

    /* renamed from: b */
    public static SharedPreferences f2985b;

    /* renamed from: c */
    public static final C9528m0 f2986c;

    /* renamed from: d */
    public static final C9497U f2987d;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f2986c = m15748b;
        f2987d = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static void m1885a(MiruroApp miruroApp) {
        Object m7903z;
        if (f2985b != null) {
            return;
        }
        SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("anilili_search_history", 0);
        f2985b = sharedPreferences;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string = sharedPreferences.getString("queries", null);
        m7903z = string != null ? (List) f2984a.m19038b(string, AbstractC10108l.m16108K(C11589d0.f49223a)) : null;
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj = (List) m7903z;
        if (obj == null) {
            obj = C1157z.f3959m;
        }
        C9528m0 c9528m0 = f2986c;
        c9528m0.getClass();
        c9528m0.m15773k(null, obj);
    }

    /* renamed from: b */
    public static void m1886b(List list) {
        Object m7903z;
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = f2985b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        sharedPreferences.edit().putString("queries", f2984a.m19039c(AbstractC10108l.m16108K(C11589d0.f49223a), list)).apply();
        m7903z = C0900B.f3255a;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("SearchHistoryStore persist failed", m1988a);
        }
    }
}
