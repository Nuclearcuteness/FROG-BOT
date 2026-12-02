package p247c4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p016B7.AbstractC0387c;
import p016B7.ThreadFactoryC0386b;
import p041E6.C0900B;
import p042E7.C0937j;
import p042E7.RunnableC0934g;
import p047F3.ExecutorC1083v;
import p050F6.AbstractC1147p;
import p068H7.C1497g;
import p070I0.C1636r;
import p071I1.AbstractC1675M;
import p071I1.AbstractComponentCallbacksC1710u;
import p071I1.C1679Q;
import p071I1.C1682U;
import p090K3.C1992i;
import p091K4.C2002A8;
import p091K4.C2072F8;
import p091K4.C2086G8;
import p091K4.C2114I8;
import p091K4.C2128J8;
import p091K4.C2142K8;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p263e4.ExecutorC6943a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7703r;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p423w7.C11862s;
import p443z1.C12309L;
import p443z1.C12322Z;
import p443z1.C12331e;
import p443z1.C12332e0;
import p443z1.C12341j;
import p443z1.C12345m;
import p446z4.C12447k;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: c4.p */
/* loaded from: classes.dex */
public final class C6507p {

    /* renamed from: a */
    public Object f26249a;

    /* renamed from: b */
    public final Object f26250b;

    /* renamed from: c */
    public Object f26251c;

    /* renamed from: d */
    public Object f26252d;

    public C6507p(WorkDatabase_Impl workDatabase_Impl) {
        this.f26249a = workDatabase_Impl;
        this.f26250b = new C6493b(workDatabase_Impl, 4);
        this.f26251c = new C6501j(workDatabase_Impl, 2);
        this.f26252d = new C6501j(workDatabase_Impl, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11368a(C6507p c6507p, String str, AbstractC3097c abstractC3097c) {
        C2114I8 c2114i8;
        int i8;
        c6507p.getClass();
        if (abstractC3097c instanceof C2114I8) {
            c2114i8 = (C2114I8) abstractC3097c;
            int i9 = c2114i8.f7666s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2114i8.f7666s = i9 - Integer.MIN_VALUE;
                Object obj = c2114i8.f7664q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2114i8.f7666s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2114i8.f7663p = c6507p;
                    c2114i8.f7666s = 1;
                    obj = c6507p.m11371c(str, c2114i8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6507p = c2114i8.f7663p;
                    AbstractC4759u.m7881Y(obj);
                }
                C12472F c12472f = (C12472F) obj;
                c12472f.m19714d();
                return c6507p.m11374f(c12472f.m19712b());
            }
        }
        c2114i8 = new C2114I8(c6507p, abstractC3097c);
        Object obj2 = c2114i8.f7664q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2114i8.f7666s;
        if (i8 != 0) {
        }
        C12472F c12472f2 = (C12472F) obj2;
        c12472f2.m19714d();
        return c6507p.m11374f(c12472f2.m19712b());
    }

    /* renamed from: w */
    public static Object m11369w(C6507p c6507p, int i8, Integer num, String str, Boolean bool, ArrayList arrayList, Integer num2, Integer num3, boolean z8, AbstractC3097c abstractC3097c, int i9) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2142K8((i9 & 32) != 0 ? null : num2, c6507p, i8, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? null : str, (i9 & 8) != 0 ? null : bool, (i9 & 64) != 0 ? null : num3, (i9 & 128) != 0 ? true : z8, (i9 & 16) != 0 ? null : arrayList, null), abstractC3097c);
    }

    /* renamed from: b */
    public void m11370b(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (((ArrayList) this.f26249a).contains(abstractComponentCallbacksC1710u)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC1710u);
        }
        synchronized (((ArrayList) this.f26249a)) {
            ((ArrayList) this.f26249a).add(abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6084w = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11371c(String str, AbstractC3097c abstractC3097c) {
        C2086G8 c2086g8;
        int i8;
        String str2;
        if (abstractC3097c instanceof C2086G8) {
            c2086g8 = (C2086G8) abstractC3097c;
            int i9 = c2086g8.f7578s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2086g8.f7578s = i9 - Integer.MIN_VALUE;
                Object obj = c2086g8.f7576q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2086g8.f7578s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2086g8.f7575p = str;
                    c2086g8.f7578s = 1;
                    obj = ((InterfaceC5042c) this.f26251c).mo350c(c2086g8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c2086g8.f7575p;
                    AbstractC4759u.m7881Y(obj);
                }
                str2 = (String) obj;
                if (str2 != null) {
                    throw new IllegalStateException("Not logged in to MyAnimeList");
                }
                C12472F c12472f = new C12472F();
                AbstractC5444k.m9028h(str, "<this>");
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, str);
                c12472f.f52579a = c12504y.m19777d();
                c12472f.m19715e("Authorization", "Bearer ".concat(str2));
                return c12472f;
            }
        }
        c2086g8 = new C2086G8(this, abstractC3097c);
        Object obj2 = c2086g8.f7576q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2086g8.f7578s;
        if (i8 != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* renamed from: d */
    public void m11372d(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26249a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = (C6501j) this.f26251c;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2166h(1, str);
        try {
            workDatabase_Impl.m10813c();
            try {
                m2170a.m4152b();
                workDatabase_Impl.m10827q();
            } finally {
                workDatabase_Impl.m10821k();
            }
        } finally {
            c6501j.m2173d(m2170a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11373e(AbstractC3097c abstractC3097c) {
        C12341j c12341j;
        int i8;
        C6507p c6507p;
        C12331e c12331e;
        if (abstractC3097c instanceof C12341j) {
            c12341j = (C12341j) abstractC3097c;
            int i9 = c12341j.f52115s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12341j.f52115s = i9 - Integer.MIN_VALUE;
                Object obj = c12341j.f52113q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12341j.f52115s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List list = (List) this.f26251c;
                    C12309L c12309l = (C12309L) this.f26252d;
                    if (list == null || list.isEmpty()) {
                        c12341j.f52112p = this;
                        c12341j.f52115s = 1;
                        obj = C12309L.m19554f(c12309l, false, c12341j);
                        if (obj != enumC2975a) {
                            c6507p = this;
                            c12331e = (C12331e) obj;
                        }
                    } else {
                        C12332e0 m19555g = c12309l.m19555g();
                        C12345m c12345m = new C12345m(c12309l, this, null);
                        c12341j.f52112p = this;
                        c12341j.f52115s = 2;
                        obj = m19555g.m19568b(c12345m, c12341j);
                        if (obj != enumC2975a) {
                            c6507p = this;
                            c12331e = (C12331e) obj;
                        }
                    }
                    return enumC2975a;
                }
                if (i8 == 1) {
                    c6507p = c12341j.f52112p;
                    AbstractC4759u.m7881Y(obj);
                    c12331e = (C12331e) obj;
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6507p = c12341j.f52112p;
                    AbstractC4759u.m7881Y(obj);
                    c12331e = (C12331e) obj;
                }
                ((C12309L) c6507p.f26252d).f52025t.m19566c(c12331e);
                return C0900B.f3255a;
            }
        }
        c12341j = new C12341j(this, abstractC3097c);
        Object obj2 = c12341j.f52113q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12341j.f52115s;
        if (i8 != 0) {
        }
        ((C12309L) c6507p.f26252d).f52025t.m19566c(c12331e);
        return C0900B.f3255a;
    }

    /* renamed from: f */
    public String m11374f(C1497g c1497g) {
        C12476J m2010f = ((C12470D) this.f26249a).m19710b(c1497g).m2010f();
        int i8 = m2010f.f52603p;
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                m2010f.close();
                return m19744m;
            }
            C3057n0.f11008a.m5415e("MAL HTTP " + i8 + " " + ((String) c1497g.f5256d) + " " + ((C12505z) c1497g.f5254b).m19787b());
            throw new IllegalStateException(("MyAnimeList HTTP " + i8).toString());
        } finally {
        }
    }

    /* renamed from: g */
    public void m11375g(Runnable runnable) {
        ((ExecutorC1083v) this.f26249a).execute(runnable);
    }

    /* renamed from: h */
    public synchronized ExecutorService m11376h() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (((ThreadPoolExecutor) this.f26249a) == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String str = AbstractC0387c.f1320h + " Dispatcher";
                AbstractC5444k.m9028h(str, "name");
                this.f26249a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ThreadFactoryC0386b(str, false));
            }
            threadPoolExecutor = (ThreadPoolExecutor) this.f26249a;
            AbstractC5444k.m9025e(threadPoolExecutor);
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    /* renamed from: i */
    public AbstractComponentCallbacksC1710u m11377i(String str) {
        C1682U c1682u = (C1682U) ((HashMap) this.f26250b).get(str);
        if (c1682u != null) {
            return c1682u.m3682j();
        }
        return null;
    }

    /* renamed from: j */
    public AbstractComponentCallbacksC1710u m11378j(String str) {
        for (C1682U c1682u : ((HashMap) this.f26250b).values()) {
            if (c1682u != null) {
                AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                if (!str.equals(m3682j.f6078q)) {
                    m3682j = m3682j.f6049H.f5873c.m11378j(str);
                }
                if (m3682j != null) {
                    return m3682j;
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public void m11379k(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        m11387s();
    }

    /* renamed from: l */
    public void m11380l(RunnableC0934g runnableC0934g) {
        runnableC0934g.f3326n.decrementAndGet();
        m11379k((ArrayDeque) this.f26251c, runnableC0934g);
    }

    /* renamed from: m */
    public ArrayList m11381m() {
        ArrayList arrayList = new ArrayList();
        for (C1682U c1682u : ((HashMap) this.f26250b).values()) {
            if (c1682u != null) {
                arrayList.add(c1682u);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public ArrayList m11382n() {
        ArrayList arrayList = new ArrayList();
        for (C1682U c1682u : ((HashMap) this.f26250b).values()) {
            if (c1682u != null) {
                arrayList.add(c1682u.m3682j());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public List m11383o() {
        ArrayList arrayList;
        if (((ArrayList) this.f26249a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f26249a)) {
            arrayList = new ArrayList((ArrayList) this.f26249a);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11384p(int i8, AbstractC3097c abstractC3097c) {
        C2128J8 c2128j8;
        int i9;
        if (abstractC3097c instanceof C2128J8) {
            c2128j8 = (C2128J8) abstractC3097c;
            int i10 = c2128j8.f7712r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2128j8.f7712r = i10 - Integer.MIN_VALUE;
                Object obj = c2128j8.f7710p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2128j8.f7712r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2128j8.f7712r = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2072F8(this, i8, null), c2128j8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C2002A8) obj).m4155a();
            }
        }
        c2128j8 = new C2128J8(this, abstractC3097c);
        Object obj2 = c2128j8.f7710p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2128j8.f7712r;
        if (i9 != 0) {
        }
        return ((C2002A8) obj2).m4155a();
    }

    /* renamed from: q */
    public void m11385q(C1682U c1682u) {
        AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
        String str = m3682j.f6078q;
        HashMap hashMap = (HashMap) this.f26250b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(m3682j.f6078q, c1682u);
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + m3682j);
        }
    }

    /* renamed from: r */
    public void m11386r(C1682U c1682u) {
        AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
        if (m3682j.f6056O) {
            ((C1679Q) this.f26252d).m3672h(m3682j);
        }
        HashMap hashMap = (HashMap) this.f26250b;
        if (hashMap.get(m3682j.f6078q) == c1682u && ((C1682U) hashMap.put(m3682j.f6078q, null)) != null && AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + m3682j);
        }
    }

    /* renamed from: s */
    public void m11387s() {
        byte[] bArr = AbstractC0387c.f1313a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f26250b).iterator();
                AbstractC5444k.m9027g(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RunnableC0934g runnableC0934g = (RunnableC0934g) it.next();
                    if (((ArrayDeque) this.f26251c).size() >= 64) {
                        break;
                    }
                    if (runnableC0934g.f3326n.get() < 5) {
                        it.remove();
                        runnableC0934g.f3326n.incrementAndGet();
                        arrayList.add(runnableC0934g);
                        ((ArrayDeque) this.f26251c).add(runnableC0934g);
                    }
                }
                m11389u();
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            RunnableC0934g runnableC0934g2 = (RunnableC0934g) arrayList.get(i8);
            ExecutorService m11376h = m11376h();
            runnableC0934g2.getClass();
            C0937j c0937j = runnableC0934g2.f3327o;
            C6507p c6507p = c0937j.f3334m.f52557m;
            byte[] bArr2 = AbstractC0387c.f1313a;
            try {
                try {
                    ((ThreadPoolExecutor) m11376h).execute(runnableC0934g2);
                } catch (RejectedExecutionException e3) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e3);
                    c0937j.m2014j(interruptedIOException);
                    runnableC0934g2.f3325m.mo435f(c0937j, interruptedIOException);
                    c0937j.f3334m.f52557m.m11380l(runnableC0934g2);
                }
            } catch (Throwable th2) {
                c0937j.f3334m.f52557m.m11380l(runnableC0934g2);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0093, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:25:0x0064, B:29:0x0074), top: B:24:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v5, types: [q7.a] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11388t(AbstractC3097c abstractC3097c) {
        C12322Z c12322z;
        int i8;
        C10725c c10725c;
        C6507p c6507p;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        C6507p c6507p2;
        try {
            if (abstractC3097c instanceof C12322Z) {
                c12322z = (C12322Z) abstractC3097c;
                int i9 = c12322z.f52075t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12322z.f52075t = i9 - Integer.MIN_VALUE;
                    Object obj = c12322z.f52073r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12322z.f52075t;
                    C0900B c0900b = C0900B.f3255a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (((C7703r) this.f26250b).m13342a0()) {
                            return c0900b;
                        }
                        c12322z.f52071p = this;
                        c10725c = (C10725c) this.f26249a;
                        c12322z.f52072q = c10725c;
                        c12322z.f52075t = 1;
                        if (c10725c.m17199d(c12322z) != enumC2975a) {
                            c6507p = this;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC10723a = c12322z.f52072q;
                        c6507p2 = c12322z.f52071p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            ((C7703r) c6507p2.f26250b).m13344c0(c0900b);
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return c0900b;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            throw th;
                        }
                    }
                    ?? r22 = c12322z.f52072q;
                    c6507p = c12322z.f52071p;
                    AbstractC4759u.m7881Y(obj);
                    c10725c = r22;
                    if (!((C7703r) c6507p.f26250b).m13342a0()) {
                        c10725c.m17201f(null);
                        return c0900b;
                    }
                    c12322z.f52071p = c6507p;
                    c12322z.f52072q = c10725c;
                    c12322z.f52075t = 2;
                    if (c6507p.m11373e(c12322z) != enumC2975a) {
                        interfaceC10723a = c10725c;
                        c6507p2 = c6507p;
                        ((C7703r) c6507p2.f26250b).m13344c0(c0900b);
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return c0900b;
                    }
                    return enumC2975a;
                }
            }
            if (!((C7703r) c6507p.f26250b).m13342a0()) {
            }
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c12322z = new C12322Z(this, abstractC3097c);
        Object obj2 = c12322z.f52073r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12322z.f52075t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
    }

    /* renamed from: u */
    public synchronized int m11389u() {
        return ((ArrayDeque) this.f26251c).size() + ((ArrayDeque) this.f26252d).size();
    }

    /* renamed from: v */
    public Bundle m11390v(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.f26251c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public C6507p(int i8) {
        switch (i8) {
            case 5:
                this.f26250b = new ArrayDeque();
                this.f26251c = new ArrayDeque();
                this.f26252d = new ArrayDeque();
                break;
            default:
                this.f26249a = new ArrayList();
                this.f26250b = new HashMap();
                this.f26251c = new HashMap();
                break;
        }
    }

    public C6507p(ExecutorService executorService) {
        this.f26251c = new Handler(Looper.getMainLooper());
        this.f26252d = new ExecutorC6943a(this);
        ExecutorC1083v executorC1083v = new ExecutorC1083v(executorService);
        this.f26249a = executorC1083v;
        this.f26250b = AbstractC7635F.m13235p(executorC1083v);
    }

    public C6507p(C12470D c12470d, C11862s c11862s) {
        C1636r c1636r = new C1636r(1, C12447k.f52458a, C12447k.class, "freshAccessToken", "freshAccessToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 2);
        this.f26249a = c12470d;
        this.f26250b = c11862s;
        this.f26251c = c1636r;
        this.f26252d = AbstractC7049p.m12336H1("https://api.myanimelist.net/v2", '/');
    }

    public C6507p(C12309L c12309l, List list) {
        this.f26252d = c12309l;
        this.f26249a = new C10725c();
        this.f26250b = AbstractC7635F.m13220a();
        this.f26251c = AbstractC1147p.m2332r1(list);
    }
}
