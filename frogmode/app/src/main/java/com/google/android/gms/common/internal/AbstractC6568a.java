package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p020C2.C0445e;
import p037E2.RunnableC0732n;
import p047F3.C1078q;
import p083J5.C1946r;
import p101L5.C2959a;
import p101L5.C2961c;
import p101L5.C2962d;
import p101L5.C2963e;
import p110M5.InterfaceC3084c;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p118N5.C3196p;
import p134P5.AbstractC3553p;
import p134P5.AbstractC3556s;
import p134P5.BinderC3558u;
import p134P5.C3533A;
import p134P5.C3536D;
import p134P5.C3540c;
import p134P5.C3542e;
import p134P5.C3545h;
import p134P5.C3555r;
import p134P5.C3560w;
import p134P5.C3561x;
import p134P5.C3562y;
import p134P5.HandlerC3557t;
import p134P5.InterfaceC3539b;
import p134P5.InterfaceC3543f;
import p134P5.ServiceConnectionC3559v;
import p220Z5.AbstractC5843a;

/* renamed from: com.google.android.gms.common.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6568a implements InterfaceC3084c {

    /* renamed from: K */
    public static final C2961c[] f26713K = new C2961c[0];

    /* renamed from: A */
    public final C3545h f26714A;

    /* renamed from: B */
    public final C3545h f26715B;

    /* renamed from: C */
    public final int f26716C;

    /* renamed from: D */
    public final String f26717D;

    /* renamed from: E */
    public volatile String f26718E;

    /* renamed from: F */
    public C2959a f26719F;

    /* renamed from: G */
    public boolean f26720G;

    /* renamed from: H */
    public volatile C3562y f26721H;

    /* renamed from: I */
    public final AtomicInteger f26722I;

    /* renamed from: J */
    public final Set f26723J;

    /* renamed from: m */
    public volatile String f26724m;

    /* renamed from: n */
    public C1078q f26725n;

    /* renamed from: o */
    public final Context f26726o;

    /* renamed from: p */
    public final Looper f26727p;

    /* renamed from: q */
    public final C3536D f26728q;

    /* renamed from: r */
    public final HandlerC3557t f26729r;

    /* renamed from: s */
    public final Object f26730s;

    /* renamed from: t */
    public final Object f26731t;

    /* renamed from: u */
    public C3555r f26732u;

    /* renamed from: v */
    public InterfaceC3539b f26733v;

    /* renamed from: w */
    public IInterface f26734w;

    /* renamed from: x */
    public final ArrayList f26735x;

    /* renamed from: y */
    public ServiceConnectionC3559v f26736y;

    /* renamed from: z */
    public int f26737z;

    public AbstractC6568a(Context context, Looper looper, int i8, C3540c c3540c, InterfaceC3088g interfaceC3088g, InterfaceC3089h interfaceC3089h) {
        synchronized (C3536D.f12833g) {
            try {
                if (C3536D.f12834h == null) {
                    C3536D.f12834h = new C3536D(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C3536D c3536d = C3536D.f12834h;
        Object obj = C2962d.f10701c;
        AbstractC3556s.m6544e(interfaceC3088g);
        AbstractC3556s.m6544e(interfaceC3089h);
        C3545h c3545h = new C3545h(interfaceC3088g);
        C3545h c3545h2 = new C3545h(interfaceC3089h);
        String str = (String) c3540c.f12846p;
        this.f26724m = null;
        this.f26730s = new Object();
        this.f26731t = new Object();
        this.f26735x = new ArrayList();
        this.f26737z = 1;
        this.f26719F = null;
        this.f26720G = false;
        this.f26721H = null;
        this.f26722I = new AtomicInteger(0);
        AbstractC3556s.m6545f(context, "Context must not be null");
        this.f26726o = context;
        AbstractC3556s.m6545f(looper, "Looper must not be null");
        this.f26727p = looper;
        AbstractC3556s.m6545f(c3536d, "Supervisor must not be null");
        this.f26728q = c3536d;
        this.f26729r = new HandlerC3557t(this, looper);
        this.f26716C = i8;
        this.f26714A = c3545h;
        this.f26715B = c3545h2;
        this.f26717D = str;
        Set set = (Set) c3540c.f12844n;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f26723J = set;
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ void m11619l(AbstractC6568a abstractC6568a) {
        int i8;
        int i9;
        synchronized (abstractC6568a.f26730s) {
            i8 = abstractC6568a.f26737z;
        }
        if (i8 == 3) {
            abstractC6568a.f26720G = true;
            i9 = 5;
        } else {
            i9 = 4;
        }
        HandlerC3557t handlerC3557t = abstractC6568a.f26729r;
        handlerC3557t.sendMessage(handlerC3557t.obtainMessage(i9, abstractC6568a.f26722I.get(), 16));
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m11620m(AbstractC6568a abstractC6568a, int i8, int i9, IInterface iInterface) {
        synchronized (abstractC6568a.f26730s) {
            try {
                if (abstractC6568a.f26737z != i8) {
                    return false;
                }
                abstractC6568a.m11622n(i9, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: A */
    public final boolean mo5459A() {
        boolean z8;
        synchronized (this.f26730s) {
            int i8 = this.f26737z;
            z8 = true;
            if (i8 != 2 && i8 != 3) {
                z8 = false;
            }
        }
        return z8;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: B */
    public final C2961c[] mo5460B() {
        C3562y c3562y = this.f26721H;
        if (c3562y == null) {
            return null;
        }
        return c3562y.f12924n;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: C */
    public final void mo5461C() {
        if (!mo5466v() || this.f26725n == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: D */
    public final String mo5462D() {
        return this.f26724m;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: E */
    public final void mo5463E(C0445e c0445e) {
        ((C3196p) c0445e.f1553n).f11547q.f11524y.post(new RunnableC0732n(9, c0445e));
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: F */
    public void mo4023F() {
        this.f26722I.incrementAndGet();
        synchronized (this.f26735x) {
            try {
                int size = this.f26735x.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((AbstractC3553p) this.f26735x.get(i8)).m6537c();
                }
                this.f26735x.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f26731t) {
            this.f26732u = null;
        }
        m11622n(1, null);
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: G */
    public final void mo5464G(InterfaceC3539b interfaceC3539b) {
        this.f26733v = interfaceC3539b;
        m11622n(2, null);
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: H */
    public boolean mo5465H() {
        return false;
    }

    /* renamed from: a */
    public abstract IInterface mo4017a(IBinder iBinder);

    /* renamed from: b */
    public C2961c[] mo4018b() {
        return f26713K;
    }

    /* renamed from: c */
    public Bundle mo4024c() {
        return null;
    }

    /* renamed from: d */
    public Bundle mo4025d() {
        return new Bundle();
    }

    /* renamed from: e */
    public final IInterface m11621e() {
        IInterface iInterface;
        synchronized (this.f26730s) {
            try {
                if (this.f26737z == 5) {
                    throw new DeadObjectException();
                }
                if (!mo5466v()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f26734w;
                AbstractC3556s.m6545f(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* renamed from: f */
    public abstract String mo4019f();

    /* renamed from: g */
    public abstract String mo4020g();

    /* renamed from: h */
    public boolean mo7135h() {
        return mo4021z() >= 211700000;
    }

    /* renamed from: i */
    public void mo4026i(C2959a c2959a) {
        c2959a.getClass();
        System.currentTimeMillis();
    }

    /* renamed from: j */
    public void mo4027j(int i8, IBinder iBinder, Bundle bundle, int i9) {
        C3560w c3560w = new C3560w(this, i8, iBinder, bundle);
        HandlerC3557t handlerC3557t = this.f26729r;
        handlerC3557t.sendMessage(handlerC3557t.obtainMessage(1, i9, -1, c3560w));
    }

    /* renamed from: k */
    public boolean mo4030k() {
        return this instanceof C1946r;
    }

    /* renamed from: n */
    public final void m11622n(int i8, IInterface iInterface) {
        C1078q c1078q;
        if ((i8 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f26730s) {
            try {
                this.f26737z = i8;
                this.f26734w = iInterface;
                if (i8 == 1) {
                    ServiceConnectionC3559v serviceConnectionC3559v = this.f26736y;
                    if (serviceConnectionC3559v != null) {
                        C3536D c3536d = this.f26728q;
                        String str = this.f26725n.f3819a;
                        AbstractC3556s.m6544e(str);
                        this.f26725n.getClass();
                        if (this.f26717D == null) {
                            this.f26726o.getClass();
                        }
                        c3536d.m6514b(str, serviceConnectionC3559v, this.f26725n.f3820b);
                        this.f26736y = null;
                    }
                } else if (i8 == 2 || i8 == 3) {
                    ServiceConnectionC3559v serviceConnectionC3559v2 = this.f26736y;
                    if (serviceConnectionC3559v2 != null && (c1078q = this.f26725n) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + c1078q.f3819a + " on com.google.android.gms");
                        C3536D c3536d2 = this.f26728q;
                        String str2 = this.f26725n.f3819a;
                        AbstractC3556s.m6544e(str2);
                        this.f26725n.getClass();
                        if (this.f26717D == null) {
                            this.f26726o.getClass();
                        }
                        c3536d2.m6514b(str2, serviceConnectionC3559v2, this.f26725n.f3820b);
                        this.f26722I.incrementAndGet();
                    }
                    ServiceConnectionC3559v serviceConnectionC3559v3 = new ServiceConnectionC3559v(this, this.f26722I.get());
                    this.f26736y = serviceConnectionC3559v3;
                    String mo4020g = mo4020g();
                    boolean mo7135h = mo7135h();
                    this.f26725n = new C1078q(mo4020g, mo7135h);
                    if (mo7135h && mo4021z() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f26725n.f3819a)));
                    }
                    C3536D c3536d3 = this.f26728q;
                    String str3 = this.f26725n.f3819a;
                    AbstractC3556s.m6544e(str3);
                    this.f26725n.getClass();
                    String str4 = this.f26717D;
                    if (str4 == null) {
                        str4 = this.f26726o.getClass().getName();
                    }
                    if (!c3536d3.m6515c(new C3533A(str3, this.f26725n.f3820b), serviceConnectionC3559v3, str4)) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f26725n.f3819a + " on com.google.android.gms");
                        int i9 = this.f26722I.get();
                        C3561x c3561x = new C3561x(this, 16);
                        HandlerC3557t handlerC3557t = this.f26729r;
                        handlerC3557t.sendMessage(handlerC3557t.obtainMessage(7, i9, -1, c3561x));
                    }
                } else if (i8 == 4) {
                    AbstractC3556s.m6544e(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: v */
    public final boolean mo5466v() {
        boolean z8;
        synchronized (this.f26730s) {
            z8 = this.f26737z == 4;
        }
        return z8;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: w */
    public final Set mo5467w() {
        return mo5465H() ? this.f26723J : Collections.EMPTY_SET;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: x */
    public final void mo5468x(String str) {
        this.f26724m = str;
        mo4023F();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p110M5.InterfaceC3084c
    /* renamed from: y */
    public final void mo5469y(InterfaceC3543f interfaceC3543f, Set set) {
        Bundle mo4025d = mo4025d();
        String str = this.f26718E;
        int i8 = C2963e.f10703a;
        Scope[] scopeArr = C3542e.f12855A;
        Bundle bundle = new Bundle();
        int i9 = this.f26716C;
        C2961c[] c2961cArr = C3542e.f12856B;
        C3542e c3542e = new C3542e(6, i9, i8, null, null, scopeArr, bundle, null, c2961cArr, c2961cArr, true, 0, false, str);
        c3542e.f12860p = this.f26726o.getPackageName();
        c3542e.f12863s = mo4025d;
        if (set != null) {
            c3542e.f12862r = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo5465H()) {
            c3542e.f12864t = new Account("<<default account>>", "com.google");
            if (interfaceC3543f != 0) {
                c3542e.f12861q = ((AbstractC5843a) interfaceC3543f).f23054f;
            }
        }
        c3542e.f12865u = f26713K;
        c3542e.f12866v = mo4018b();
        if (mo4030k()) {
            c3542e.f12869y = true;
        }
        try {
            synchronized (this.f26731t) {
                try {
                    C3555r c3555r = this.f26732u;
                    if (c3555r != null) {
                        c3555r.m6539W(new BinderC3558u(this, this.f26722I.get()), c3542e);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e3) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e3);
            int i10 = this.f26722I.get();
            HandlerC3557t handlerC3557t = this.f26729r;
            handlerC3557t.sendMessage(handlerC3557t.obtainMessage(6, i10, 3));
        } catch (RemoteException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            mo4027j(8, null, null, this.f26722I.get());
        } catch (SecurityException e9) {
            throw e9;
        } catch (RuntimeException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            mo4027j(8, null, null, this.f26722I.get());
        }
    }
}
