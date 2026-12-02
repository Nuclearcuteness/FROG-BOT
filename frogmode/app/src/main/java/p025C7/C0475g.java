package p025C7;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import p016B7.AbstractC0387c;
import p034D7.AbstractC0640a;
import p042E7.C0940m;
import p042E7.C0941n;
import p068H7.C1503m;
import p136P7.AbstractC3580b;
import p136P7.C3585g;
import p195W6.AbstractC5444k;

/* renamed from: C7.g */
/* loaded from: classes.dex */
public final class C0475g extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ int f1670e;

    /* renamed from: f */
    public final /* synthetic */ Object f1671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0475g(int i8, Object obj, String str) {
        super(str, true);
        this.f1670e = i8;
        this.f1671f = obj;
    }

    /* renamed from: b */
    private final long m1192b() {
        C0476h c0476h = (C0476h) this.f1671f;
        synchronized (c0476h) {
            if (!c0476h.f1692x || c0476h.f1693y) {
                return -1L;
            }
            try {
                c0476h.m1197E();
            } catch (IOException unused) {
                c0476h.f1694z = true;
            }
            try {
                if (c0476h.m1203m()) {
                    c0476h.m1195A();
                    c0476h.f1689u = 0;
                }
            } catch (IOException unused2) {
                c0476h.f1677A = true;
                c0476h.f1687s = AbstractC3580b.m6624b(new C3585g());
            }
            return -1L;
        }
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        switch (this.f1670e) {
            case 0:
                return m1192b();
            case 1:
                ((C1503m) this.f1671f).mo15a();
                return -1L;
            default:
                C0941n c0941n = (C0941n) this.f1671f;
                long nanoTime = System.nanoTime();
                Iterator it = c0941n.f3371d.iterator();
                int i8 = 0;
                long j8 = Long.MIN_VALUE;
                C0940m c0940m = null;
                int i9 = 0;
                while (it.hasNext()) {
                    C0940m c0940m2 = (C0940m) it.next();
                    AbstractC5444k.m9027g(c0940m2, "connection");
                    synchronized (c0940m2) {
                        if (c0941n.m2030b(c0940m2, nanoTime) > 0) {
                            i9++;
                        } else {
                            i8++;
                            long j9 = nanoTime - c0940m2.f3367q;
                            if (j9 > j8) {
                                c0940m = c0940m2;
                                j8 = j9;
                            }
                        }
                    }
                }
                long j10 = c0941n.f3368a;
                if (j8 < j10 && i8 <= 5) {
                    if (i8 > 0) {
                        return j10 - j8;
                    }
                    if (i9 > 0) {
                        return j10;
                    }
                    return -1L;
                }
                AbstractC5444k.m9025e(c0940m);
                synchronized (c0940m) {
                    if (!c0940m.f3366p.isEmpty()) {
                        return 0L;
                    }
                    if (c0940m.f3367q + j8 != nanoTime) {
                        return 0L;
                    }
                    c0940m.f3360j = true;
                    c0941n.f3371d.remove(c0940m);
                    Socket socket = c0940m.f3354d;
                    AbstractC5444k.m9025e(socket);
                    AbstractC0387c.m935e(socket);
                    if (!c0941n.f3371d.isEmpty()) {
                        return 0L;
                    }
                    c0941n.f3369b.m1497a();
                    return 0L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475g(String str, C1503m c1503m) {
        super(str, true);
        this.f1670e = 1;
        this.f1671f = c1503m;
    }
}
