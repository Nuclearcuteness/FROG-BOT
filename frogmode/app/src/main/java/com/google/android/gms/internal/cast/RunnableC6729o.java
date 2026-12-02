package com.google.android.gms.internal.cast;

import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.net.C10375b;
import p003A2.C0047P;
import p007A7.C0178b;
import p026D.C0478A;
import p040E5.C0883k;
import p040E5.C0886n;
import p040E5.C0890r;
import p040E5.C0891s;
import p058G5.C1305h;
import p083J5.C1930b;
import p083J5.C1939k;
import p112N.C3113J;
import p134P5.AbstractC3556s;
import p172U1.C4679c;
import p189W0.C5179E;
import p220Z5.HandlerC5847e;
import p283g6.AbstractC7517e;
import p283g6.C7516d;
import p283g6.C7518f;
import p283g6.InterfaceC7514b;
import p287h1.C7534h;
import p349o.C10310f;
import p349o.C10319o;
import p349o.MenuC10317m;
import p349o.ViewOnKeyListenerC10311g;
import p386s1.C10872b;
import p403u3.AbstractServiceC11307z;
import p403u3.C11297p;
import p436y3.C12066A;

/* renamed from: com.google.android.gms.internal.cast.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC6729o implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27135m;

    /* renamed from: n */
    public final /* synthetic */ Object f27136n;

    /* renamed from: o */
    public final /* synthetic */ Object f27137o;

    /* renamed from: p */
    public final /* synthetic */ Object f27138p;

    /* renamed from: q */
    public final /* synthetic */ Object f27139q;

    public /* synthetic */ RunnableC6729o(C6733p c6733p, C12066A c12066a, C12066A c12066a2, C7534h c7534h) {
        this.f27135m = 0;
        this.f27136n = c6733p;
        this.f27137o = c12066a;
        this.f27138p = c12066a2;
        this.f27139q = c7534h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [E5.s] */
    @Override // java.lang.Runnable
    public final void run() {
        int i8;
        C0478A c0478a;
        C11297p c11297p = null;
        Object obj = this.f27138p;
        Object obj2 = this.f27137o;
        Object obj3 = this.f27139q;
        Object obj4 = this.f27136n;
        boolean z8 = false;
        switch (this.f27135m) {
            case 0:
                C6749t c6749t = ((C6733p) obj4).f27143a;
                c6749t.getClass();
                Set set = c6749t.f27169b;
                boolean isEmpty = new HashSet(set).isEmpty();
                C1930b c1930b = C6749t.f27167i;
                C7534h c7534h = (C7534h) obj3;
                if (isEmpty) {
                    c1930b.m3977b("No need to prepare transfer without any callback", new Object[0]);
                    c7534h.m13049a(null);
                    return;
                }
                if (((C12066A) obj2).f50917k != 1) {
                    c1930b.m3977b("No need to prepare transfer when transferring from local", new Object[0]);
                    c7534h.m13049a(null);
                    return;
                }
                C1305h m12041a = c6749t.m12041a();
                if (m12041a == null || !m12041a.m2760g()) {
                    c1930b.m3977b("No need to prepare transfer when there is no media session", new Object[0]);
                    c7534h.m13049a(null);
                    return;
                }
                c1930b.m3977b("Prepare route transfer for changing endpoint", new Object[0]);
                C12066A c12066a = (C12066A) obj;
                if (c12066a.f50917k == 0) {
                    C6598H0.m11815a(EnumC6706i0.f27082c0);
                    i8 = 1;
                } else {
                    i8 = CastDevice.m11601b(c12066a.f50924r) == null ? 3 : 2;
                }
                c6749t.f27172e = i8;
                c6749t.f27174g = c7534h;
                c1930b.m3977b("notify transferring with type = %d", Integer.valueOf(i8));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    C6686d0 c6686d0 = (C6686d0) it.next();
                    int i9 = c6749t.f27172e;
                    switch (c6686d0.f26977a) {
                        case 0:
                            C6694f0.f27016j.m3977b("onTransferring with type = %d", Integer.valueOf(i9));
                            C6694f0 c6694f0 = (C6694f0) c6686d0.f26978b;
                            c6694f0.f27025i = true;
                            c6694f0.m11985c();
                            C6758v0 m11996b = c6694f0.f27019c.m11996b(c6694f0.f27023g);
                            C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
                            m12027m.m11999c();
                            C6742r0.m12036v((C6742r0) m12027m.f27051n, i9);
                            m11996b.m12049e((C6742r0) m12027m.m11997a());
                            c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 230);
                            break;
                        default:
                            C0047P c0047p = new C0047P(10, 8);
                            C0178b c0178b = (C0178b) c6686d0.f26978b;
                            c0047p.f107p = Boolean.valueOf(((BinderC6681c) c0178b.f633n).f26969h == 2);
                            C0178b.m427A(c0178b, new C6676a3(c0047p));
                            C6671Z2 m428B = c0178b.m428B();
                            C6672a c6672a = new C6672a(new C4679c(i9));
                            c6672a.f26951c = m428B.f26943h;
                            m428B.f26938c.add(c6672a);
                            break;
                    }
                }
                c6749t.f27175h = null;
                AbstractC3556s.m6541b();
                if (m12041a.m2776x()) {
                    m12041a.f4513g = new C7516d();
                    C1305h.f4506l.m3977b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo m2756c = m12041a.m2756c();
                    C0890r m2757d = m12041a.m2757d();
                    if (m2756c == null) {
                        c11297p = null;
                    } else if (m2757d != null) {
                        Boolean bool = Boolean.TRUE;
                        long m2754a = m12041a.m2754a();
                        C0886n c0886n = m2757d.f3205H;
                        double d8 = m2757d.f3211p;
                        if (Double.compare(d8, 2.0d) > 0 || Double.compare(d8, 0.5d) < 0) {
                            throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                        }
                        c11297p = new C0891s(new C0883k(m2756c, c0886n, bool, m2754a, d8, m2757d.f3218w, m2757d.f3198A, null, null, null, null, 0L), null);
                    }
                    if (c11297p != null) {
                        m12041a.f4513g.m13036b(c11297p);
                    } else {
                        m12041a.f4513g.m13035a(new C1939k());
                    }
                    c0478a = m12041a.f4513g.f30983a;
                } else {
                    C1939k c1939k = new C1939k();
                    c0478a = new C0478A();
                    c0478a.m1215g(c1939k);
                }
                c0478a.m1210b(new C6741r(c6749t));
                ((C3113J) c0478a.f1700c).m5488e(new C7518f(AbstractC7517e.f30984a, (InterfaceC7514b) new C6741r(c6749t)));
                c0478a.m1217i();
                HandlerC5847e handlerC5847e = c6749t.f27170c;
                AbstractC3556s.m6544e(handlerC5847e);
                RunnableC6745s runnableC6745s = c6749t.f27171d;
                AbstractC3556s.m6544e(runnableC6745s);
                handlerC5847e.postDelayed(runnableC6745s, 10000L);
                return;
            case 1:
                C10310f c10310f = (C10310f) obj4;
                if (c10310f != null) {
                    C5179E c5179e = (C5179E) obj3;
                    ((ViewOnKeyListenerC10311g) c5179e.f20878n).f44019L = true;
                    c10310f.f44006b.m16499c(false);
                    ((ViewOnKeyListenerC10311g) c5179e.f20878n).f44019L = false;
                }
                C10319o c10319o = (C10319o) obj2;
                if (c10319o.isEnabled() && c10319o.hasSubMenu()) {
                    ((MenuC10317m) obj).m16505q(c10319o, null, 4);
                    return;
                }
                return;
            default:
                C10375b c10375b = (C10375b) obj3;
                C11297p c11297p2 = (C11297p) ((AbstractServiceC11307z) c10375b.f44270n).f48023q.get(((Messenger) ((C10375b) obj4).f44270n).getBinder());
                String str = (String) obj2;
                if (c11297p2 == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                    return;
                }
                AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c10375b.f44270n;
                abstractServiceC11307z.getClass();
                HashMap hashMap = c11297p2.f47994f;
                IBinder iBinder = (IBinder) obj;
                try {
                    if (iBinder != null) {
                        List list = (List) hashMap.get(str);
                        if (list != null) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (iBinder == ((C10872b) it2.next()).f46268a) {
                                    it2.remove();
                                    z8 = true;
                                }
                            }
                            if (list.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                    } else if (hashMap.remove(str) != null) {
                        z8 = true;
                    }
                    if (z8) {
                        return;
                    }
                    Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    return;
                } finally {
                    abstractServiceC11307z.f48024r = null;
                }
        }
    }

    public /* synthetic */ RunnableC6729o(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f27135m = i8;
        this.f27139q = obj;
        this.f27136n = obj2;
        this.f27137o = obj3;
        this.f27138p = obj4;
    }
}
