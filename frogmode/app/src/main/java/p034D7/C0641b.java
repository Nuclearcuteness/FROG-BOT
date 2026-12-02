package p034D7;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p085J7.AbstractC1965l;
import p195W6.AbstractC5444k;

/* renamed from: D7.b */
/* loaded from: classes.dex */
public final class C0641b {

    /* renamed from: a */
    public final C0643d f2267a;

    /* renamed from: b */
    public final String f2268b;

    /* renamed from: c */
    public boolean f2269c;

    /* renamed from: d */
    public AbstractC0640a f2270d;

    /* renamed from: e */
    public final ArrayList f2271e;

    /* renamed from: f */
    public boolean f2272f;

    public C0641b(C0643d c0643d, String str) {
        AbstractC5444k.m9028h(c0643d, "taskRunner");
        AbstractC5444k.m9028h(str, "name");
        this.f2267a = c0643d;
        this.f2268b = str;
        this.f2271e = new ArrayList();
    }

    /* renamed from: a */
    public final void m1497a() {
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (this.f2267a) {
            if (m1498b()) {
                this.f2267a.m1508d(this);
            }
        }
    }

    /* renamed from: b */
    public final boolean m1498b() {
        AbstractC0640a abstractC0640a = this.f2270d;
        if (abstractC0640a != null && abstractC0640a.f2264b) {
            this.f2272f = true;
        }
        ArrayList arrayList = this.f2271e;
        boolean z8 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC0640a) arrayList.get(size)).f2264b) {
                AbstractC0640a abstractC0640a2 = (AbstractC0640a) arrayList.get(size);
                if (C0643d.f2276i.isLoggable(Level.FINE)) {
                    AbstractC1965l.m4111e(abstractC0640a2, this, "canceled");
                }
                arrayList.remove(size);
                z8 = true;
            }
        }
        return z8;
    }

    /* renamed from: c */
    public final void m1499c(AbstractC0640a abstractC0640a, long j8) {
        AbstractC5444k.m9028h(abstractC0640a, "task");
        synchronized (this.f2267a) {
            if (!this.f2269c) {
                if (m1500e(abstractC0640a, j8, false)) {
                    this.f2267a.m1508d(this);
                }
            } else if (abstractC0640a.f2264b) {
                if (C0643d.f2276i.isLoggable(Level.FINE)) {
                    AbstractC1965l.m4111e(abstractC0640a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C0643d.f2276i.isLoggable(Level.FINE)) {
                    AbstractC1965l.m4111e(abstractC0640a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: e */
    public final boolean m1500e(AbstractC0640a abstractC0640a, long j8, boolean z8) {
        AbstractC5444k.m9028h(abstractC0640a, "task");
        C0641b c0641b = abstractC0640a.f2265c;
        if (c0641b != this) {
            if (c0641b != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            abstractC0640a.f2265c = this;
        }
        C0307x c0307x = this.f2267a.f2277a;
        long nanoTime = System.nanoTime();
        long j9 = nanoTime + j8;
        ArrayList arrayList = this.f2271e;
        int indexOf = arrayList.indexOf(abstractC0640a);
        if (indexOf != -1) {
            if (abstractC0640a.f2266d <= j9) {
                if (C0643d.f2276i.isLoggable(Level.FINE)) {
                    AbstractC1965l.m4111e(abstractC0640a, this, "already scheduled");
                    return false;
                }
            }
            arrayList.remove(indexOf);
        }
        abstractC0640a.f2266d = j9;
        if (C0643d.f2276i.isLoggable(Level.FINE)) {
            AbstractC1965l.m4111e(abstractC0640a, this, z8 ? "run again after ".concat(AbstractC1965l.m4120p(j9 - nanoTime)) : "scheduled after ".concat(AbstractC1965l.m4120p(j9 - nanoTime)));
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i8 = -1;
                break;
            }
            Object obj = arrayList.get(i9);
            i9++;
            if (((AbstractC0640a) obj).f2266d - nanoTime > j8) {
                break;
            }
            i8++;
        }
        if (i8 == -1) {
            i8 = arrayList.size();
        }
        arrayList.add(i8, abstractC0640a);
        return i8 == 0;
    }

    /* renamed from: f */
    public final void m1501f() {
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (this.f2267a) {
            this.f2269c = true;
            if (m1498b()) {
                this.f2267a.m1508d(this);
            }
        }
    }

    public final String toString() {
        return this.f2268b;
    }
}
