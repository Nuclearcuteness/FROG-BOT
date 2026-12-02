package p047F3;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.atomic.AtomicBoolean;
import p001A0.C0020b;
import p041E6.C0916o;
import p090K3.C1992i;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: F3.t */
/* loaded from: classes.dex */
public abstract class AbstractC1081t {

    /* renamed from: a */
    public final WorkDatabase f3830a;

    /* renamed from: b */
    public final AtomicBoolean f3831b;

    /* renamed from: c */
    public final C0916o f3832c;

    public AbstractC1081t(WorkDatabase workDatabase) {
        AbstractC5444k.m9028h(workDatabase, "database");
        this.f3830a = workDatabase;
        this.f3831b = new AtomicBoolean(false);
        this.f3832c = AbstractC12295c.m19507B(new C0020b(6, this));
    }

    /* renamed from: a */
    public final C1992i m2170a() {
        this.f3830a.m10811a();
        return this.f3831b.compareAndSet(false, true) ? (C1992i) this.f3832c.getValue() : m2171b();
    }

    /* renamed from: b */
    public final C1992i m2171b() {
        String mo2172c = mo2172c();
        WorkDatabase workDatabase = this.f3830a;
        workDatabase.getClass();
        workDatabase.m10811a();
        workDatabase.m10812b();
        return workDatabase.m10818h().getWritableDatabase().m4141e(mo2172c);
    }

    /* renamed from: c */
    public abstract String mo2172c();

    /* renamed from: d */
    public final void m2173d(C1992i c1992i) {
        AbstractC5444k.m9028h(c1992i, "statement");
        if (c1992i == ((C1992i) this.f3832c.getValue())) {
            this.f3831b.set(false);
        }
    }
}
