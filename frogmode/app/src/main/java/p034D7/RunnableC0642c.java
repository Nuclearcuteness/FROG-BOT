package p034D7;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.view.MotionEvent;
import androidx.lifecycle.C6180C;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import p009B0.C0307x;
import p047F3.C1072k;
import p047F3.C1073l;
import p050F6.C1120B;
import p059G6.C1332j;
import p070I0.C1660z;
import p071I1.AbstractC1675M;
import p085J7.AbstractC1965l;
import p090K3.C1985b;
import p090K3.C1992i;
import p195W6.AbstractC5444k;
import p247c4.C6496e;
import p376r.C10734b;
import p442z0.AbstractC12295c;

/* renamed from: D7.c */
/* loaded from: classes.dex */
public final class RunnableC0642c implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f2273m;

    /* renamed from: n */
    public final /* synthetic */ Object f2274n;

    public /* synthetic */ RunnableC0642c(int i8, Object obj) {
        this.f2273m = i8;
        this.f2274n = obj;
    }

    /* renamed from: b */
    private final void m1502b() {
        AbstractC0640a m1507c;
        long j8;
        while (true) {
            C0643d c0643d = (C0643d) this.f2274n;
            synchronized (c0643d) {
                m1507c = c0643d.m1507c();
            }
            if (m1507c == null) {
                return;
            }
            C0641b c0641b = m1507c.f2265c;
            AbstractC5444k.m9025e(c0641b);
            C0643d c0643d2 = (C0643d) this.f2274n;
            boolean isLoggable = C0643d.f2276i.isLoggable(Level.FINE);
            if (isLoggable) {
                C0307x c0307x = c0641b.f2267a.f2277a;
                j8 = System.nanoTime();
                AbstractC1965l.m4111e(m1507c, c0641b, "starting");
            } else {
                j8 = -1;
            }
            try {
                C0643d.m1505a(c0643d2, m1507c);
                if (isLoggable) {
                    C0307x c0307x2 = c0641b.f2267a.f2277a;
                    AbstractC1965l.m4111e(m1507c, c0641b, "finished run in ".concat(AbstractC1965l.m4120p(System.nanoTime() - j8)));
                }
            } finally {
            }
        }
    }

    /* renamed from: c */
    private final void m1503c() {
        Set set;
        ReentrantReadWriteLock.ReadLock readLock = ((C1073l) this.f2274n).f3787a.f25406i.readLock();
        AbstractC5444k.m9027g(readLock, "readWriteLock.readLock()");
        readLock.lock();
        try {
            try {
            } finally {
                readLock.unlock();
                ((C1073l) this.f2274n).getClass();
            }
        } catch (SQLiteException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
            set = C1120B.f3914m;
        } catch (IllegalStateException e8) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e8);
            set = C1120B.f3914m;
        }
        if (((C1073l) this.f2274n).m2150a()) {
            if (((C1073l) this.f2274n).f3792f.compareAndSet(true, false)) {
                if (((C1073l) this.f2274n).f3787a.m10818h().getWritableDatabase().m4145q()) {
                    return;
                }
                C1985b writableDatabase = ((C1073l) this.f2274n).f3787a.m10818h().getWritableDatabase();
                writableDatabase.m4140c();
                try {
                    set = m1504a();
                    writableDatabase.m4138A();
                    if (set.isEmpty()) {
                        return;
                    }
                    C1073l c1073l = (C1073l) this.f2274n;
                    synchronized (c1073l.f3796j) {
                        Iterator it = c1073l.f3796j.iterator();
                        while (true) {
                            C10734b c10734b = (C10734b) it;
                            if (c10734b.hasNext()) {
                                ((C1072k) ((Map.Entry) c10734b.next()).getValue()).m2149a(set);
                            }
                        }
                    }
                } finally {
                    writableDatabase.m4142i();
                }
            }
        }
    }

    /* renamed from: a */
    public C1332j m1504a() {
        C1073l c1073l = (C1073l) this.f2274n;
        C1332j c1332j = new C1332j();
        Cursor m10823m = c1073l.f3787a.m10823m(new C6496e("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        while (m10823m.moveToNext()) {
            try {
                c1332j.add(Integer.valueOf(m10823m.getInt(0)));
            } finally {
            }
        }
        m10823m.close();
        C1332j m19531h = AbstractC12295c.m19531h(c1332j);
        if (m19531h.f4598m.isEmpty()) {
            return m19531h;
        }
        if (((C1073l) this.f2274n).f3794h == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C1992i c1992i = ((C1073l) this.f2274n).f3794h;
        if (c1992i == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        c1992i.m4152b();
        return m19531h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f2273m) {
            case 0:
                m1502b();
                return;
            case 1:
                m1503c();
                return;
            case 2:
                C1660z c1660z = (C1660z) this.f2274n;
                c1660z.removeCallbacks(this);
                MotionEvent motionEvent = c1660z.f5828z0;
                if (motionEvent != null) {
                    boolean z8 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z8) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i8 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    C1660z c1660z2 = (C1660z) this.f2274n;
                    c1660z2.m3584K(motionEvent, i8, c1660z2.f5756A0, false);
                    return;
                }
                return;
            case 3:
                ((AbstractC1675M) this.f2274n).m3615A(true);
                return;
            default:
                synchronized (((C6180C) this.f2274n).f24775a) {
                    obj = ((C6180C) this.f2274n).f24780f;
                    ((C6180C) this.f2274n).f24780f = C6180C.f24774k;
                }
                ((C6180C) this.f2274n).m10563d(obj);
                return;
        }
    }
}
