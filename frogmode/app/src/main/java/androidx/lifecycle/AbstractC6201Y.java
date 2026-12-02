package androidx.lifecycle;

import java.util.Iterator;
import p122O1.C3238c;

/* renamed from: androidx.lifecycle.Y */
/* loaded from: classes.dex */
public abstract class AbstractC6201Y {

    /* renamed from: a */
    public final C3238c f24851a = new C3238c();

    /* renamed from: a */
    public final void m10589a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        C3238c c3238c = this.f24851a;
        if (c3238c != null) {
            if (c3238c.f11693d) {
                C3238c.m5643a(autoCloseable);
                return;
            }
            synchronized (c3238c.f11690a) {
                autoCloseable2 = (AutoCloseable) c3238c.f11691b.put(str, autoCloseable);
            }
            C3238c.m5643a(autoCloseable2);
        }
    }

    /* renamed from: b */
    public final void m10590b() {
        C3238c c3238c = this.f24851a;
        if (c3238c != null && !c3238c.f11693d) {
            c3238c.f11693d = true;
            synchronized (c3238c.f11690a) {
                try {
                    Iterator it = c3238c.f11691b.values().iterator();
                    while (it.hasNext()) {
                        C3238c.m5643a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c3238c.f11692c.iterator();
                    while (it2.hasNext()) {
                        C3238c.m5643a((AutoCloseable) it2.next());
                    }
                    c3238c.f11692c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mo359d();
    }

    /* renamed from: c */
    public final AutoCloseable m10591c(String str) {
        AutoCloseable autoCloseable;
        C3238c c3238c = this.f24851a;
        if (c3238c == null) {
            return null;
        }
        synchronized (c3238c.f11690a) {
            autoCloseable = (AutoCloseable) c3238c.f11691b.get(str);
        }
        return autoCloseable;
    }

    /* renamed from: d */
    public void mo359d() {
    }
}
