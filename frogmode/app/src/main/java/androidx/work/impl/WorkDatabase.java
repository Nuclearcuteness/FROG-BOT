package androidx.work.impl;

import android.database.Cursor;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p047F3.C1066e;
import p047F3.C1073l;
import p047F3.ExecutorC1083v;
import p047F3.InterfaceC1067f;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p081J3.InterfaceC1904c;
import p081J3.InterfaceC1906e;
import p090K3.C1985b;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6496e;
import p247c4.C6499h;
import p247c4.C6502k;
import p247c4.C6505n;
import p247c4.C6507p;
import p247c4.C6516y;
import p304j$.util.DesugarCollections;

/* loaded from: classes.dex */
public abstract class WorkDatabase {

    /* renamed from: a */
    public volatile C1985b f25398a;

    /* renamed from: b */
    public Executor f25399b;

    /* renamed from: c */
    public ExecutorC1083v f25400c;

    /* renamed from: d */
    public InterfaceC1904c f25401d;

    /* renamed from: f */
    public boolean f25403f;

    /* renamed from: g */
    public ArrayList f25404g;

    /* renamed from: k */
    public final Map f25408k;

    /* renamed from: l */
    public final LinkedHashMap f25409l;

    /* renamed from: e */
    public final C1073l f25402e = mo10814d();

    /* renamed from: h */
    public final LinkedHashMap f25405h = new LinkedHashMap();

    /* renamed from: i */
    public final ReentrantReadWriteLock f25406i = new ReentrantReadWriteLock();

    /* renamed from: j */
    public final ThreadLocal f25407j = new ThreadLocal();

    public WorkDatabase() {
        Map synchronizedMap = DesugarCollections.synchronizedMap(new LinkedHashMap());
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f25408k = synchronizedMap;
        this.f25409l = new LinkedHashMap();
    }

    /* renamed from: s */
    public static Object m10810s(Class cls, InterfaceC1904c interfaceC1904c) {
        if (cls.isInstance(interfaceC1904c)) {
            return interfaceC1904c;
        }
        if (interfaceC1904c instanceof InterfaceC1067f) {
            return m10810s(cls, ((InterfaceC1067f) interfaceC1904c).m2146b());
        }
        return null;
    }

    /* renamed from: a */
    public final void m10811a() {
        if (!this.f25403f && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* renamed from: b */
    public final void m10812b() {
        if (!m10818h().getWritableDatabase().m4145q() && this.f25407j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    /* renamed from: c */
    public final void m10813c() {
        m10811a();
        m10811a();
        C1985b writableDatabase = m10818h().getWritableDatabase();
        this.f25402e.m2153d(writableDatabase);
        if (writableDatabase.m4146t()) {
            writableDatabase.m4140c();
        } else {
            writableDatabase.m4139b();
        }
    }

    /* renamed from: d */
    public abstract C1073l mo10814d();

    /* renamed from: e */
    public abstract InterfaceC1904c mo10815e(C1066e c1066e);

    /* renamed from: f */
    public abstract C6494c mo10816f();

    /* renamed from: g */
    public List mo10817g(LinkedHashMap linkedHashMap) {
        AbstractC5444k.m9028h(linkedHashMap, "autoMigrationSpecs");
        return C1157z.f3959m;
    }

    /* renamed from: h */
    public final InterfaceC1904c m10818h() {
        InterfaceC1904c interfaceC1904c = this.f25401d;
        if (interfaceC1904c != null) {
            return interfaceC1904c;
        }
        AbstractC5444k.m9032l("internalOpenHelper");
        throw null;
    }

    /* renamed from: i */
    public Set mo10819i() {
        return C1120B.f3914m;
    }

    /* renamed from: j */
    public Map mo10820j() {
        return C1119A.f3913m;
    }

    /* renamed from: k */
    public final void m10821k() {
        m10818h().getWritableDatabase().m4142i();
        if (m10818h().getWritableDatabase().m4145q()) {
            return;
        }
        C1073l c1073l = this.f25402e;
        if (c1073l.f3792f.compareAndSet(false, true)) {
            Executor executor = c1073l.f3787a.f25399b;
            if (executor != null) {
                executor.execute(c1073l.f3799m);
            } else {
                AbstractC5444k.m9032l("internalQueryExecutor");
                throw null;
            }
        }
    }

    /* renamed from: l */
    public abstract C6496e mo10822l();

    /* renamed from: m */
    public final Cursor m10823m(InterfaceC1906e interfaceC1906e) {
        m10811a();
        m10812b();
        return m10818h().getWritableDatabase().m4147u(interfaceC1906e);
    }

    /* renamed from: n */
    public abstract C6499h mo10824n();

    /* renamed from: o */
    public final Object m10825o(Callable callable) {
        m10813c();
        try {
            Object call = callable.call();
            m10827q();
            return call;
        } finally {
            m10821k();
        }
    }

    /* renamed from: p */
    public final void m10826p(Runnable runnable) {
        m10813c();
        try {
            runnable.run();
            m10827q();
        } finally {
            m10821k();
        }
    }

    /* renamed from: q */
    public final void m10827q() {
        m10818h().getWritableDatabase().m4138A();
    }

    /* renamed from: r */
    public abstract C6502k mo10828r();

    /* renamed from: t */
    public abstract C6505n mo10829t();

    /* renamed from: u */
    public abstract C6507p mo10830u();

    /* renamed from: v */
    public abstract C6516y mo10831v();

    /* renamed from: w */
    public abstract C6491A mo10832w();
}
