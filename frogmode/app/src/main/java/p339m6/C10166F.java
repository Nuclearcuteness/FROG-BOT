package p339m6;

import java.util.logging.Logger;

/* renamed from: m6.F */
/* loaded from: classes3.dex */
public final class C10166F {

    /* renamed from: a */
    public final Object f43506a = new Object();

    /* renamed from: b */
    public final String f43507b;

    /* renamed from: c */
    public volatile Logger f43508c;

    public C10166F(Class cls) {
        this.f43507b = cls.getName();
    }

    /* renamed from: a */
    public final Logger m16270a() {
        Logger logger = this.f43508c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f43506a) {
            try {
                Logger logger2 = this.f43508c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f43507b);
                this.f43508c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
