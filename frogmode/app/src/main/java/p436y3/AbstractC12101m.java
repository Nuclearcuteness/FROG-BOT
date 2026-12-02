package p436y3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: y3.m */
/* loaded from: classes3.dex */
public abstract class AbstractC12101m extends AbstractC12102n {

    /* renamed from: a */
    public final Object f51046a = new Object();

    /* renamed from: b */
    public Executor f51047b;

    /* renamed from: c */
    public C12108t f51048c;

    /* renamed from: d */
    public C12097i f51049d;

    /* renamed from: e */
    public ArrayList f51050e;

    /* renamed from: j */
    public String mo19271j() {
        return null;
    }

    /* renamed from: k */
    public String mo19272k() {
        return null;
    }

    /* renamed from: l */
    public final void m19326l(C12097i c12097i, ArrayList arrayList) {
        if (c12097i == null) {
            throw new NullPointerException("groupRoute must not be null");
        }
        synchronized (this.f51046a) {
            try {
                try {
                    Executor executor = this.f51047b;
                    if (executor != null) {
                        executor.execute(new RunnableC12099k(this, this.f51048c, c12097i, arrayList, 1));
                    } else {
                        this.f51049d = c12097i;
                        this.f51050e = new ArrayList(arrayList);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    /* renamed from: m */
    public abstract void mo19273m(String str);

    /* renamed from: n */
    public abstract void mo19274n(String str);

    /* renamed from: o */
    public abstract void mo19275o(List list);
}
