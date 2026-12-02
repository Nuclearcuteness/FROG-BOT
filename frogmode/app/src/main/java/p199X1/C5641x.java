package p199X1;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p003A2.RunnableC0045N;
import p055G2.RunnableC1218c;
import p391s6.C10891b;
import p391s6.C10896g;
import p391s6.C10897h;

/* renamed from: X1.x */
/* loaded from: classes3.dex */
public final class C5641x {

    /* renamed from: f */
    public static C5641x f22526f;

    /* renamed from: a */
    public int f22527a;

    /* renamed from: b */
    public boolean f22528b;

    /* renamed from: c */
    public final Object f22529c;

    /* renamed from: d */
    public final Object f22530d;

    /* renamed from: e */
    public final Object f22531e;

    public C5641x(C10896g c10896g, String str) {
        this.f22529c = c10896g;
        C10897h c10897h = c10896g.f46326n;
        this.f22530d = new int[(c10897h.f46330d * 2) + 2];
        int i8 = c10897h.f46328b.f11241b;
        C10891b c10891b = new C10891b();
        c10891b.f46301a = str;
        this.f22531e = c10891b;
        this.f22527a = str.length();
        this.f22528b = false;
    }

    /* renamed from: a */
    public static synchronized C5641x m9389a(Context context) {
        C5641x c5641x;
        synchronized (C5641x.class) {
            try {
                if (f22526f == null) {
                    f22526f = new C5641x(context);
                }
                c5641x = f22526f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5641x;
    }

    /* renamed from: b */
    public int m9390b() {
        int i8;
        synchronized (this.f22531e) {
            i8 = this.f22527a;
        }
        return i8;
    }

    /* renamed from: c */
    public void m9391c(int i8) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f22530d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C5639v c5639v = (C5639v) it.next();
            if (c5639v.f22521a.get() == null) {
                copyOnWriteArrayList.remove(c5639v);
            }
        }
        synchronized (this.f22531e) {
            try {
                if (this.f22528b && this.f22527a == i8) {
                    return;
                }
                this.f22528b = true;
                this.f22527a = i8;
                Iterator it2 = ((CopyOnWriteArrayList) this.f22530d).iterator();
                while (it2.hasNext()) {
                    C5639v c5639v2 = (C5639v) it2.next();
                    c5639v2.getClass();
                    c5639v2.f22522b.execute(new RunnableC1218c(10, c5639v2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C5641x(Context context) {
        Executor m9344q = AbstractC5619b.m9344q();
        this.f22529c = m9344q;
        this.f22530d = new CopyOnWriteArrayList();
        this.f22531e = new Object();
        this.f22527a = 0;
        m9344q.execute(new RunnableC0045N(this, 17, context));
    }
}
