package com.anilili.p250ui.manga;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.util.Set;
import p050F6.AbstractC1130L;
import p070I0.AbstractC1573U;
import p093K6.InterfaceC2717d;
import p166T3.C4516q;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4878a;
import p193W4.C5417y;
import p195W6.AbstractC5444k;
import p307j1.AbstractC8901m;
import p307j1.C8899k;
import p307j1.C8908t;

/* loaded from: classes3.dex */
public final class MangaChapterReminderWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangaChapterReminderWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "parameters");
    }

    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        String m7561c = this.f17473b.f25390b.m7561c("key");
        if (m7561c == null) {
            return new C4516q();
        }
        String m7561c2 = this.f17473b.f25390b.m7561c("title");
        if (m7561c2 == null) {
            return new C4516q();
        }
        String m7561c3 = this.f17473b.f25390b.m7561c("date");
        if (m7561c3 == null) {
            m7561c3 = "";
        }
        C8908t c8908t = new C8908t(this.f17472a);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            AbstractC1573U.m3464l();
            NotificationChannel m8042b = AbstractC4878a.m8042b();
            if (i8 >= 26) {
                AbstractC8901m.m14818b(c8908t.f37257b, m8042b);
            }
        }
        PendingIntent activity = PendingIntent.getActivity(this.f17472a, m7561c.hashCode(), new Intent(this.f17472a, (Class<?>) MainActivity.class).addFlags(603979776).putExtra("frog.manga.publisherTitle", m7561c2), 201326592);
        if (c8908t.m14855a()) {
            try {
                int hashCode = m7561c.hashCode();
                C8899k c8899k = new C8899k(this.f17472a, "manga_chapter_reminders");
                c8899k.f37235z.icon = R.drawable.ic_notification;
                c8899k.f37214e = C8899k.m14789c(m7561c2);
                c8899k.f37215f = C8899k.m14789c("Your chapter reminder for " + m7561c3 + ". Check the source for availability.");
                c8899k.f37216g = activity;
                c8899k.m14797i(16, true);
                c8899k.f37229t = "reminder";
                c8908t.m14856c("manga-chapter", hashCode, c8899k.m14791b());
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        C5417y c5417y = C5417y.f22035a;
        Context context = this.f17472a;
        AbstractC5444k.m9027g(context, "getApplicationContext(...)");
        synchronized (c5417y) {
            c5417y.m8880a(context);
            C5417y.m8879c(context, AbstractC1130L.m2240S((Set) C5417y.f22036b.getValue(), m7561c));
        }
        return new C4518s();
    }
}
