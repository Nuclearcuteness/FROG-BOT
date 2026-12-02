package p042E7;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p016B7.AbstractC0387c;
import p025C7.C0475g;
import p034D7.C0641b;
import p034D7.C0643d;
import p085J7.C1967n;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p449z7.C12480a;

/* renamed from: E7.n */
/* loaded from: classes.dex */
public final class C0941n {

    /* renamed from: a */
    public final long f3368a;

    /* renamed from: b */
    public final C0641b f3369b;

    /* renamed from: c */
    public final C0475g f3370c;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f3371d;

    public C0941n(C0643d c0643d) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        AbstractC5444k.m9028h(c0643d, "taskRunner");
        AbstractC5444k.m9028h(timeUnit, "timeUnit");
        this.f3368a = timeUnit.toNanos(5L);
        this.f3369b = c0643d.m1509e();
        this.f3370c = new C0475g(2, this, AbstractC5147m.m8448s(new StringBuilder(), AbstractC0387c.f1320h, " ConnectionPool"));
        this.f3371d = new ConcurrentLinkedQueue();
    }

    /* renamed from: a */
    public final boolean m2029a(C12480a c12480a, C0937j c0937j, List list, boolean z8) {
        AbstractC5444k.m9028h(c0937j, "call");
        Iterator it = this.f3371d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            C0940m c0940m = (C0940m) it.next();
            AbstractC5444k.m9027g(c0940m, "connection");
            synchronized (c0940m) {
                if (z8) {
                    if (!(c0940m.f3357g != null)) {
                        continue;
                    }
                }
                if (c0940m.m2024i(c12480a, list)) {
                    c0937j.m2006b(c0940m);
                    return true;
                }
            }
        }
    }

    /* renamed from: b */
    public final int m2030b(C0940m c0940m, long j8) {
        byte[] bArr = AbstractC0387c.f1313a;
        ArrayList arrayList = c0940m.f3366p;
        int i8 = 0;
        while (i8 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i8);
            if (reference.get() != null) {
                i8++;
            } else {
                String str = "A connection to " + c0940m.f3352b.f52614a.f52631h + " was leaked. Did you forget to close a response body?";
                C1967n c1967n = C1967n.f7104a;
                C1967n.f7104a.mo4039k(((C0935h) reference).f3328a, str);
                arrayList.remove(i8);
                c0940m.f3360j = true;
                if (arrayList.isEmpty()) {
                    c0940m.f3367q = j8 - this.f3368a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
