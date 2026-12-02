package p028D1;

import android.content.Context;
import android.os.Handler;
import android.os.Trace;
import p041E6.C0900B;
import p041E6.C0914m;
import p109M4.C3057n0;
import p109M4.C3059o0;
import p174U3.AbstractC4759u;
import p360p1.AbstractC10559i;

/* renamed from: D1.p */
/* loaded from: classes.dex */
public final class RunnableC0544p implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f1914m;

    public /* synthetic */ RunnableC0544p(int i8) {
        this.f1914m = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Object m7903z;
        switch (this.f1914m) {
            case 0:
                try {
                    int i8 = AbstractC10559i.f44735a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C0539k.m1336c()) {
                        C0539k.m1335a().m1338d();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i9 = AbstractC10559i.f44735a;
                    Trace.endSection();
                    throw th;
                }
            default:
                Handler handler = C3059o0.f11025c;
                if (handler == null || C3059o0.f11024b.get() <= 0 || (context = C3059o0.f11029g) == null) {
                    return;
                }
                try {
                    C3059o0.m5421a(context);
                    m7903z = C0900B.f3255a;
                } catch (Throwable th2) {
                    m7903z = AbstractC4759u.m7903z(th2);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("performance sample failed", m1988a);
                }
                handler.postDelayed(this, 30000L);
                return;
        }
    }
}
