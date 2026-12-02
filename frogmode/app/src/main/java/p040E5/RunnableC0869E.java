package p040E5;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6753u;
import java.util.Iterator;
import p049F5.C1096d;
import p049F5.C1102j;
import p049F5.C1108p;
import p049F5.InterfaceC1110r;
import p101L5.C2959a;

/* renamed from: E5.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0869E implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f3069m;

    /* renamed from: n */
    public final /* synthetic */ BinderC0871G f3070n;

    /* renamed from: o */
    public final /* synthetic */ int f3071o;

    public /* synthetic */ RunnableC0869E(BinderC0871G binderC0871G, int i8, int i9) {
        this.f3069m = i9;
        this.f3070n = binderC0871G;
        this.f3071o = i8;
    }

    /* renamed from: a */
    private final void m1935a() {
        BinderC0871G binderC0871G = this.f3070n;
        C0872H c0872h = binderC0871G.f3076f;
        c0872h.f3097w = -1;
        c0872h.f3098x = -1;
        c0872h.f3093s = null;
        c0872h.f3094t = null;
        c0872h.f3095u = 0.0d;
        c0872h.m1961k();
        c0872h.f3096v = false;
        c0872h.f3099y = null;
        C0872H c0872h2 = binderC0871G.f3076f;
        c0872h2.f3083E = 1;
        int i8 = this.f3071o;
        synchronized (c0872h2.f3082D) {
            try {
                Iterator it = binderC0871G.f3076f.f3082D.iterator();
                while (it.hasNext()) {
                    InterfaceC1110r interfaceC1110r = ((C1102j) it.next()).f3905a.f3891e;
                    if (interfaceC1110r != null) {
                        try {
                            C2959a c2959a = new C2959a(i8);
                            C1108p c1108p = (C1108p) interfaceC1110r;
                            Parcel m9630k0 = c1108p.m9630k0();
                            AbstractC6753u.m12046c(m9630k0, c2959a);
                            c1108p.m9627P1(m9630k0, 3);
                        } catch (RemoteException e3) {
                            C1096d.f3888m.m3976a(e3, "Unable to call %s on %s.", "onDisconnected", InterfaceC1110r.class.getSimpleName());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        binderC0871G.f3076f.m1958h();
        C0872H c0872h3 = binderC0871G.f3076f;
        c0872h3.m1956f(c0872h3.f3084j);
    }

    /* renamed from: b */
    private final void m1936b() {
        Iterator it;
        BinderC0871G binderC0871G = this.f3070n;
        int i8 = this.f3071o;
        if (i8 == 0) {
            C0872H c0872h = binderC0871G.f3076f;
            c0872h.f3083E = 2;
            c0872h.f3086l = true;
            c0872h.f3087m = true;
            synchronized (c0872h.f3082D) {
                try {
                    Iterator it2 = binderC0871G.f3076f.f3082D.iterator();
                    while (it2.hasNext()) {
                        ((C1102j) it2.next()).m2220a();
                    }
                } finally {
                }
            }
            return;
        }
        C0872H c0872h2 = binderC0871G.f3076f;
        c0872h2.f3083E = 1;
        synchronized (c0872h2.f3082D) {
            try {
                it = binderC0871G.f3076f.f3082D.iterator();
            } catch (RemoteException e3) {
                C1096d.f3888m.m3976a(e3, "Unable to call %s on %s.", "onConnectionFailed", InterfaceC1110r.class.getSimpleName());
            } finally {
            }
            while (it.hasNext()) {
                InterfaceC1110r interfaceC1110r = ((C1102j) it.next()).f3905a.f3891e;
                if (interfaceC1110r != null) {
                    C2959a c2959a = new C2959a(i8);
                    C1108p c1108p = (C1108p) interfaceC1110r;
                    Parcel m9630k0 = c1108p.m9630k0();
                    AbstractC6753u.m12046c(m9630k0, c2959a);
                    c1108p.m9627P1(m9630k0, 3);
                }
            }
        }
        binderC0871G.f3076f.m1958h();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3069m) {
            case 0:
                m1935a();
                return;
            case 1:
                m1936b();
                return;
            case 2:
                this.f3070n.f3076f.f3081C.m2195c(this.f3071o);
                return;
            default:
                BinderC0871G binderC0871G = this.f3070n;
                C0872H c0872h = binderC0871G.f3076f;
                c0872h.f3083E = 3;
                int i8 = this.f3071o;
                synchronized (c0872h.f3082D) {
                    try {
                        Iterator it = binderC0871G.f3076f.f3082D.iterator();
                        while (it.hasNext()) {
                            InterfaceC1110r interfaceC1110r = ((C1102j) it.next()).f3905a.f3891e;
                            if (interfaceC1110r != null) {
                                try {
                                    C1108p c1108p = (C1108p) interfaceC1110r;
                                    Parcel m9630k0 = c1108p.m9630k0();
                                    m9630k0.writeInt(i8);
                                    c1108p.m9627P1(m9630k0, 2);
                                } catch (RemoteException e3) {
                                    C1096d.f3888m.m3976a(e3, "Unable to call %s on %s.", "onConnectionSuspended", InterfaceC1110r.class.getSimpleName());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
