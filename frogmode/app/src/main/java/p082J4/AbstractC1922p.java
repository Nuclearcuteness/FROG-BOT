package p082J4;

import android.content.Context;
import android.os.Build;
import com.anilili.MiruroApp;
import com.anilili.data.reminder.ReleaseSyncWorker;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p109M4.C3057n0;
import p166T3.C4489E;
import p166T3.C4490F;
import p166T3.C4503d;
import p166T3.C4522w;
import p166T3.C4523x;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p256d4.C6841h;

/* renamed from: J4.p */
/* loaded from: classes.dex */
public abstract class AbstractC1922p {

    /* renamed from: a */
    public static final C4503d f6944a;

    static {
        f6944a = new C4503d(new C6841h(null), 2, false, false, false, false, -1L, -1L, Build.VERSION.SDK_INT >= 24 ? AbstractC1147p.m2337w1(new LinkedHashSet()) : C1120B.f3914m);
    }

    /* renamed from: a */
    public static void m3961a(int i8, Context context, String str) {
        C4523x c4523x = (C4523x) ((C4522w) ((C4522w) new C4522w(ReleaseSyncWorker.class).m7550a("release-sync")).m7553f(f6944a)).m7551b();
        C3057n0.m5402f(C3057n0.f11008a, "release_sync", "work.enqueued", AbstractC1125G.m2226e0(new C0911j("reason", str), new C0911j("policy", AbstractC0203L.m496A(i8))), 8);
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s.m7851g(applicationContext).m7549a("automatic-release-sync-now", i8, c4523x);
    }

    /* renamed from: b */
    public static void m3962b(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m3961a(1, context, "explicit");
    }

    /* renamed from: c */
    public static void m3963c(MiruroApp miruroApp) {
        C4490F c4490f = (C4490F) ((C4489E) ((C4489E) new C4489E(ReleaseSyncWorker.class, 3L, TimeUnit.HOURS).m7550a("release-sync")).m7553f(f6944a)).m7551b();
        Context applicationContext = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s.m7851g(applicationContext).m7855e("automatic-release-sync", 3, c4490f);
    }
}
