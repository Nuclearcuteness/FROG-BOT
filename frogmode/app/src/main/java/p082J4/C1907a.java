package p082J4;

import android.content.Context;
import android.os.Build;
import com.anilili.MiruroApp;
import com.anilili.data.reminder.AiringPollWorker;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p100L4.C2880c2;
import p166T3.C4489E;
import p166T3.C4490F;
import p166T3.C4503d;
import p166T3.C4522w;
import p166T3.C4523x;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p256d4.C6841h;
import p322k7.C9528m0;

/* renamed from: J4.a */
/* loaded from: classes.dex */
public final class C1907a {

    /* renamed from: a */
    public static final C4503d f6882a;

    static {
        f6882a = new C4503d(new C6841h(null), 2, false, false, false, false, -1L, -1L, Build.VERSION.SDK_INT >= 24 ? AbstractC1147p.m2337w1(new LinkedHashSet()) : C1120B.f3914m);
    }

    /* renamed from: a */
    public static void m3940a(Context context) {
        AbstractC5444k.m9028h(context, "context");
        C4523x c4523x = (C4523x) ((C4522w) ((C4522w) new C4522w(AiringPollWorker.class).m7550a("airing-poll")).m7553f(f6882a)).m7551b();
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s.m7851g(applicationContext).m7549a("anilist-airing-poll-now", 1, c4523x);
    }

    /* renamed from: b */
    public static void m3941b(Context context, boolean z8) {
        AbstractC5444k.m9028h(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s m7851g = C4757s.m7851g(applicationContext);
        if (!z8) {
            m7851g.m7853c("anilist-airing-poll");
        } else {
            TimeUnit timeUnit = TimeUnit.MINUTES;
            m7851g.m7855e("anilist-airing-poll", 2, (C4490F) ((C4489E) ((C4489E) ((C4489E) new C4489E(AiringPollWorker.class, 15L, timeUnit).m7550a("airing-poll")).m7553f(f6882a)).m7552e(1, 10L, timeUnit)).m7551b());
        }
    }

    /* renamed from: c */
    public static void m3942c(MiruroApp miruroApp) {
        m3941b(miruroApp, ((Boolean) ((C9528m0) C2880c2.f10329v.f40064m).getValue()).booleanValue());
    }
}
