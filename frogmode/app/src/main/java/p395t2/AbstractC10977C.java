package p395t2;

import android.net.Uri;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p037E2.InterfaceC0736r;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p199X1.AbstractRunnableFutureC5643z;
import p225a2.C5889m;
import p236b2.C6319e;
import p236b2.C6320f;
import p236b2.C6324j;
import p236b2.C6336v;
import p236b2.InterfaceC6316b;
import p304j$.util.Objects;

/* renamed from: t2.C */
/* loaded from: classes3.dex */
public abstract class AbstractC10977C implements InterfaceC10997t {

    /* renamed from: a */
    public final long f46620a;

    /* renamed from: b */
    public final long f46621b;

    /* renamed from: c */
    public final C5889m f46622c;

    /* renamed from: d */
    public final InterfaceC0736r f46623d;

    /* renamed from: e */
    public final ArrayList f46624e;

    /* renamed from: f */
    public final C6319e f46625f;

    /* renamed from: g */
    public final InterfaceC6316b f46626g;

    /* renamed from: h */
    public final C6324j f46627h;

    /* renamed from: i */
    public final Executor f46628i;

    /* renamed from: j */
    public final long f46629j;

    /* renamed from: k */
    public final ArrayList f46630k;

    /* renamed from: l */
    public volatile boolean f46631l;

    public AbstractC10977C(C4662M c4662m, InterfaceC0736r interfaceC0736r, C6319e c6319e, Executor executor, long j8, long j9) {
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        this.f46622c = m17897d(c4656h.f18070a);
        this.f46623d = interfaceC0736r;
        this.f46624e = new ArrayList(c4656h.f18074e);
        this.f46625f = c6319e;
        this.f46628i = executor;
        this.f46620a = j8;
        this.f46621b = j9;
        InterfaceC6316b interfaceC6316b = c6319e.f25517m;
        interfaceC6316b.getClass();
        this.f46626g = interfaceC6316b;
        this.f46627h = C6324j.f25545a;
        this.f46630k = new ArrayList();
        this.f46629j = AbstractC5617G.m9277V(20000L);
    }

    /* renamed from: d */
    public static C5889m m17897d(Uri uri) {
        Map map = Collections.EMPTY_MAP;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        return new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 1);
    }

    /* renamed from: f */
    public static void m17898f(List list, C6324j c6324j, long j8) {
        HashMap hashMap = new HashMap();
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            C10975A c10975a = (C10975A) list.get(i9);
            String m10892a = c6324j.m10892a(c10975a.f46615n);
            Integer num = (Integer) hashMap.get(m10892a);
            C10975A c10975a2 = num == null ? null : (C10975A) list.get(num.intValue());
            if (c10975a2 != null) {
                long j9 = c10975a2.f46614m;
                if (c10975a.f46614m <= j9 + j8) {
                    C5889m c5889m = c10975a2.f46615n;
                    Uri uri = c5889m.f23179a;
                    C5889m c5889m2 = c10975a.f46615n;
                    if (uri.equals(c5889m2.f23179a)) {
                        long j10 = c5889m.f23185g;
                        if (j10 != -1 && c5889m.f23184f + j10 == c5889m2.f23184f && Objects.equals(c5889m.f23186h, c5889m2.f23186h) && c5889m.f23187i == c5889m2.f23187i && c5889m.f23181c == c5889m2.f23181c && c5889m.f23183e.equals(c5889m2.f23183e)) {
                            long j11 = c5889m2.f23185g;
                            C5889m m9752d = c5889m.m9752d(0L, j11 != -1 ? j10 + j11 : -1L);
                            num.getClass();
                            list.set(num.intValue(), new C10975A(j9, m9752d));
                        }
                    }
                }
            }
            hashMap.put(m10892a, Integer.valueOf(i8));
            list.set(i8, c10975a);
            i8++;
        }
        AbstractC5617G.m9287c0(i8, list.size(), list);
    }

    @Override // p395t2.InterfaceC10997t
    /* renamed from: a */
    public final void mo17899a(C10988k c10988k) {
        C6320f m10884b;
        byte[] bArr;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        try {
            C6320f m10884b2 = this.f46625f.m10884b();
            InterfaceC10998u interfaceC10998u = (InterfaceC10998u) m17901c(new C11001x(this, m10884b2, this.f46622c), false);
            if (!this.f46624e.isEmpty()) {
                interfaceC10998u = (InterfaceC10998u) interfaceC10998u.mo15049a(this.f46624e);
            }
            ArrayList mo15867e = mo15867e(m10884b2, interfaceC10998u, false);
            Collections.sort(mo15867e);
            m17898f(mo15867e, this.f46627h, this.f46629j);
            int size = mo15867e.size();
            long j8 = 0;
            long j9 = 0;
            int i8 = 0;
            for (int size2 = mo15867e.size() - 1; size2 >= 0; size2--) {
                C5889m c5889m = ((C10975A) mo15867e.get(size2)).f46615n;
                String m10892a = this.f46627h.m10892a(c5889m);
                long j10 = c5889m.f23185g;
                if (j10 == -1) {
                    long m7225k = AbstractC4069E1.m7225k(((C6336v) this.f46626g).m10924k(m10892a));
                    if (m7225k != -1) {
                        j10 = m7225k - c5889m.f23184f;
                    }
                }
                long j11 = j10;
                long m10921h = ((C6336v) this.f46626g).m10921h(c5889m.f23184f, j11, m10892a);
                j9 += m10921h;
                if (j11 != -1) {
                    if (j11 == m10921h) {
                        i8++;
                        mo15867e.remove(size2);
                    }
                    if (j8 != -1) {
                        j8 += j11;
                    }
                } else {
                    j8 = -1;
                }
            }
            C11003z c11003z = new C11003z(c10988k, j8, size, j9, i8);
            arrayDeque.addAll(mo15867e);
            while (!this.f46631l && !arrayDeque.isEmpty()) {
                if (arrayDeque2.isEmpty()) {
                    m10884b = this.f46625f.m10884b();
                    bArr = new byte[131072];
                } else {
                    C10976B c10976b = (C10976B) arrayDeque2.removeFirst();
                    m10884b = c10976b.f46616t;
                    bArr = c10976b.f46618v;
                }
                C10976B c10976b2 = new C10976B((C10975A) arrayDeque.removeFirst(), m10884b, c11003z, bArr);
                m17900b(c10976b2);
                this.f46628i.execute(c10976b2);
                for (int size3 = this.f46630k.size() - 1; size3 >= 0; size3--) {
                    C10976B c10976b3 = (C10976B) this.f46630k.get(size3);
                    if (arrayDeque.isEmpty() || c10976b3.f22539n.m9376f()) {
                        try {
                            c10976b3.get();
                            m17902g(size3);
                            arrayDeque2.addLast(c10976b3);
                        } catch (ExecutionException e3) {
                            Throwable cause = e3.getCause();
                            cause.getClass();
                            if (!(cause instanceof IOException)) {
                                throw cause;
                            }
                            throw ((IOException) cause);
                        }
                    }
                }
                c10976b2.f22538m.m9373c();
            }
            for (int i9 = 0; i9 < this.f46630k.size(); i9++) {
                ((AbstractRunnableFutureC5643z) this.f46630k.get(i9)).cancel(true);
            }
            for (int size4 = this.f46630k.size() - 1; size4 >= 0; size4--) {
                ((AbstractRunnableFutureC5643z) this.f46630k.get(size4)).m9433a();
                m17902g(size4);
            }
        } catch (Throwable th) {
            for (int i10 = 0; i10 < this.f46630k.size(); i10++) {
                ((AbstractRunnableFutureC5643z) this.f46630k.get(i10)).cancel(true);
            }
            for (int size5 = this.f46630k.size() - 1; size5 >= 0; size5--) {
                ((AbstractRunnableFutureC5643z) this.f46630k.get(size5)).m9433a();
                m17902g(size5);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public final void m17900b(AbstractRunnableFutureC5643z abstractRunnableFutureC5643z) {
        synchronized (this.f46630k) {
            try {
                if (this.f46631l) {
                    throw new InterruptedException();
                }
                this.f46630k.add(abstractRunnableFutureC5643z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final Object m17901c(AbstractRunnableFutureC5643z abstractRunnableFutureC5643z, boolean z8) {
        if (z8) {
            abstractRunnableFutureC5643z.run();
            try {
                return abstractRunnableFutureC5643z.get();
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                String str = AbstractC5617G.f22445a;
                throw e3;
            }
        }
        if (this.f46631l) {
            throw new InterruptedException();
        }
        m17900b(abstractRunnableFutureC5643z);
        this.f46628i.execute(abstractRunnableFutureC5643z);
        try {
            try {
                Object obj = abstractRunnableFutureC5643z.get();
                abstractRunnableFutureC5643z.m9433a();
                synchronized (this.f46630k) {
                    this.f46630k.remove(abstractRunnableFutureC5643z);
                }
                return obj;
            } catch (ExecutionException e8) {
                Throwable cause2 = e8.getCause();
                cause2.getClass();
                if (cause2 instanceof IOException) {
                    throw ((IOException) cause2);
                }
                String str2 = AbstractC5617G.f22445a;
                throw e8;
            }
        } catch (Throwable th) {
            abstractRunnableFutureC5643z.m9433a();
            m17903h(abstractRunnableFutureC5643z);
            throw th;
        }
    }

    @Override // p395t2.InterfaceC10997t
    public final void cancel() {
        synchronized (this.f46630k) {
            try {
                this.f46631l = true;
                for (int i8 = 0; i8 < this.f46630k.size(); i8++) {
                    ((AbstractRunnableFutureC5643z) this.f46630k.get(i8)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public abstract ArrayList mo15867e(C6320f c6320f, InterfaceC10998u interfaceC10998u, boolean z8);

    /* renamed from: g */
    public final void m17902g(int i8) {
        synchronized (this.f46630k) {
            this.f46630k.remove(i8);
        }
    }

    /* renamed from: h */
    public final void m17903h(AbstractRunnableFutureC5643z abstractRunnableFutureC5643z) {
        synchronized (this.f46630k) {
            this.f46630k.remove(abstractRunnableFutureC5643z);
        }
    }

    @Override // p395t2.InterfaceC10997t
    public final void remove() {
        C6324j c6324j = this.f46627h;
        InterfaceC6316b interfaceC6316b = this.f46626g;
        C5889m c5889m = this.f46622c;
        C6319e c6319e = this.f46625f;
        C6320f m10885c = c6319e.m10885c(null, c6319e.f25520p | 1);
        try {
            try {
                ArrayList mo15867e = mo15867e(m10885c, (InterfaceC10998u) m17901c(new C11001x(this, m10885c, c5889m), true), true);
                for (int i8 = 0; i8 < mo15867e.size(); i8++) {
                    ((C6336v) interfaceC6316b).m10927n(c6324j.m10892a(((C10975A) mo15867e.get(i8)).f46615n));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            ((C6336v) interfaceC6316b).m10927n(c6324j.m10892a(c5889m));
        }
    }
}
