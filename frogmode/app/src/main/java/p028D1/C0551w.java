package p028D1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p002A1.C0027a;
import p008B.AbstractC0203L;
import p042E7.C0943p;
import p213Y6.AbstractC5779a;
import p304j$.util.Objects;
import p316k1.AbstractC8970b;
import p369q1.AbstractC10678c;
import p369q1.C10679d;
import p369q1.C10684i;

/* renamed from: D1.w */
/* loaded from: classes.dex */
public final class C0551w implements InterfaceC0538j {

    /* renamed from: a */
    public final Context f1927a;

    /* renamed from: b */
    public final C10679d f1928b;

    /* renamed from: c */
    public final C0027a f1929c;

    /* renamed from: d */
    public final Object f1930d;

    /* renamed from: e */
    public Handler f1931e;

    /* renamed from: f */
    public ThreadPoolExecutor f1932f;

    /* renamed from: g */
    public ThreadPoolExecutor f1933g;

    /* renamed from: h */
    public AbstractC5779a f1934h;

    public C0551w(Context context, C10679d c10679d) {
        C0027a c0027a = C0552x.f1935d;
        this.f1930d = new Object();
        AbstractC8970b.m15024i(context, "Context cannot be null");
        this.f1927a = context.getApplicationContext();
        this.f1928b = c10679d;
        this.f1929c = c0027a;
    }

    @Override // p028D1.InterfaceC0538j
    /* renamed from: a */
    public final void mo1334a(AbstractC5779a abstractC5779a) {
        synchronized (this.f1930d) {
            this.f1934h = abstractC5779a;
        }
        m1365c();
    }

    /* renamed from: b */
    public final void m1364b() {
        synchronized (this.f1930d) {
            try {
                this.f1934h = null;
                Handler handler = this.f1931e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1931e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1933g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1932f = null;
                this.f1933g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m1365c() {
        synchronized (this.f1930d) {
            try {
                if (this.f1934h == null) {
                    return;
                }
                if (this.f1932f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0529a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1933g = threadPoolExecutor;
                    this.f1932f = threadPoolExecutor;
                }
                this.f1932f.execute(new RunnableC0550v(0, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final C10684i m1366d() {
        try {
            C0027a c0027a = this.f1929c;
            Context context = this.f1927a;
            C10679d c10679d = this.f1928b;
            c0027a.getClass();
            Object[] objArr = {c10679d};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C0943p m17169a = AbstractC10678c.m17169a(context, Collections.unmodifiableList(arrayList));
            int i8 = m17169a.f3375n;
            if (i8 != 0) {
                throw new RuntimeException(AbstractC0203L.m513n("fetchFonts failed (", i8, ")"));
            }
            C10684i[] c10684iArr = (C10684i[]) ((List) m17169a.f3376o).get(0);
            if (c10684iArr == null || c10684iArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c10684iArr[0];
        } catch (PackageManager.NameNotFoundException e3) {
            throw new RuntimeException("provider not found", e3);
        }
    }
}
