package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import com.anilili.p250ui.manga.MangaChapterReminderWorker;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p166T3.C4486B;
import p166T3.C4522w;
import p166T3.C4523x;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: W4.y */
/* loaded from: classes3.dex */
public final class C5417y {

    /* renamed from: a */
    public static final C5417y f22035a = new C5417y();

    /* renamed from: b */
    public static final C9528m0 f22036b;

    /* renamed from: c */
    public static final C9497U f22037c;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1120B.f3914m);
        f22036b = m15748b;
        f22037c = new C9497U(m15748b);
    }

    /* renamed from: c */
    public static void m8879c(Context context, LinkedHashSet linkedHashSet) {
        C9528m0 c9528m0 = f22036b;
        c9528m0.getClass();
        c9528m0.m15773k(null, linkedHashSet);
        context.getSharedPreferences("frog_manga_chapter_reminders", 0).edit().putStringSet("keys", linkedHashSet).apply();
    }

    /* renamed from: a */
    public final synchronized void m8880a(Context context) {
        AbstractC5444k.m9028h(context, "context");
        C9528m0 c9528m0 = f22036b;
        SharedPreferences sharedPreferences = context.getSharedPreferences("frog_manga_chapter_reminders", 0);
        Set<String> set = C1120B.f3914m;
        Set<String> stringSet = sharedPreferences.getStringSet("keys", set);
        if (stringSet != null) {
            set = stringSet;
        }
        Set m2337w1 = AbstractC1147p.m2337w1(set);
        c9528m0.getClass();
        c9528m0.m15773k(null, m2337w1);
    }

    /* renamed from: b */
    public final synchronized void m8881b(Context context, C5318Y c5318y, long j8) {
        synchronized (this) {
            try {
                AbstractC5444k.m9028h(context, "context");
                long currentTimeMillis = j8 - System.currentTimeMillis();
                if (currentTimeMillis <= 0) {
                    return;
                }
                m8880a(context);
                C4522w c4522w = new C4522w(MangaChapterReminderWorker.class);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                AbstractC5444k.m9028h(timeUnit, "timeUnit");
                c4522w.f17410c.f26280g = timeUnit.toMillis(currentTimeMillis);
                if (Long.MAX_VALUE - System.currentTimeMillis() <= c4522w.f17410c.f26280g) {
                    throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
                }
                C0911j[] c0911jArr = {new C0911j("key", c5318y.m8811c()), new C0911j("title", c5318y.f21511a), new C0911j("date", c5318y.f21515e)};
                C4486B c4486b = new C4486B();
                for (int i8 = 0; i8 < 3; i8++) {
                    C0911j c0911j = c0911jArr[i8];
                    c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
                }
                c4522w.f17410c.f26278e = c4486b.m7542a();
                C4523x c4523x = (C4523x) c4522w.m7551b();
                C4757s.m7851g(context).m7549a("manga-reminder:" + c5318y.m8811c(), 1, c4523x);
                m8879c(context, AbstractC1130L.m2243V((Set) f22036b.getValue(), c5318y.m8811c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
