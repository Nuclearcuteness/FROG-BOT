package p449z7;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.util.Collection;
import p025C7.C0473e;
import p025C7.C0476h;
import p034D7.C0643d;
import p068H7.C1497g;
import p195W6.AbstractC5444k;

/* renamed from: z7.g */
/* loaded from: classes.dex */
public final class C12486g implements Closeable, Flushable, AutoCloseable {

    /* renamed from: m */
    public final C0476h f52654m;

    public C12486g(File file, long j8) {
        this.f52654m = new C0476h(file, j8, C0643d.f2275h);
    }

    /* renamed from: b */
    public final void m19758b() {
        C0476h c0476h = this.f52654m;
        synchronized (c0476h) {
            try {
                c0476h.m1202l();
                Collection values = c0476h.f1688t.values();
                AbstractC5444k.m9027g(values, "lruEntries.values");
                for (C0473e c0473e : (C0473e[]) values.toArray(new C0473e[0])) {
                    AbstractC5444k.m9027g(c0473e, "entry");
                    c0476h.m1196B(c0473e);
                }
                c0476h.f1694z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m19759c(C1497g c1497g) {
        AbstractC5444k.m9028h(c1497g, "request");
        C0476h c0476h = this.f52654m;
        String m19729i = AbstractC12474H.m19729i((C12505z) c1497g.f5254b);
        synchronized (c0476h) {
            AbstractC5444k.m9028h(m19729i, "key");
            c0476h.m1202l();
            c0476h.m1198b();
            C0476h.m1194F(m19729i);
            C0473e c0473e = (C0473e) c0476h.f1688t.get(m19729i);
            if (c0473e == null) {
                return;
            }
            c0476h.m1196B(c0473e);
            if (c0476h.f1686r <= c0476h.f1682n) {
                c0476h.f1694z = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f52654m.close();
    }

    /* renamed from: e */
    public final synchronized void m19760e() {
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f52654m.flush();
    }
}
