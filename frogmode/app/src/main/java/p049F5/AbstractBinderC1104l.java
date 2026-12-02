package p049F5;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.BinderC6681c;
import com.google.android.gms.internal.cast.BinderC6737q;
import com.google.android.gms.internal.cast.C6701h;
import com.google.android.gms.internal.cast.C6705i;
import com.google.android.gms.internal.cast.C6717l;
import com.google.android.gms.internal.cast.C6721m;
import com.google.android.gms.internal.cast.RunnableC6709j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p083J5.C1930b;
import p095L.C2770w;
import p185V5.BinderC5038b;
import p192W3.RunnableC5244h;
import p220Z5.HandlerC5847e;
import p229a6.AbstractBinderC6024a;
import p339m6.RunnableC10201z;
import p436y3.AbstractC12105q;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12104p;
import p436y3.C12112x;

/* renamed from: F5.l */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC1104l extends AbstractBinderC6024a {

    /* renamed from: f */
    public final /* synthetic */ int f3908f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractBinderC1104l(String str, int i8) {
        super(str, 1);
        this.f3908f = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        int i9 = 0;
        r2 = 0;
        int i10 = 0;
        int i11 = 1;
        switch (this.f3908f) {
            case 0:
                if (i8 == 1) {
                    BinderC5038b binderC5038b = new BinderC5038b((BinderC6681c) this);
                    parcel2.writeNoException();
                    AbstractC6753u.m12047d(parcel2, binderC5038b);
                } else if (i8 == 2) {
                    BinderC6681c binderC6681c = (BinderC6681c) this;
                    C1930b c1930b = BinderC6681c.f26966i;
                    Log.i(c1930b.f6967a, c1930b.m3979d("onAppEnteredForeground", new Object[0]));
                    binderC6681c.f26969h = 1;
                    Iterator it = binderC6681c.f26968g.iterator();
                    while (it.hasNext()) {
                        ((C6717l) it.next()).f27119a.m12016m();
                    }
                    parcel2.writeNoException();
                } else if (i8 == 3) {
                    BinderC6681c binderC6681c2 = (BinderC6681c) this;
                    C1930b c1930b2 = BinderC6681c.f26966i;
                    Log.i(c1930b2.f6967a, c1930b2.m3979d("onAppEnteredBackground", new Object[0]));
                    binderC6681c2.f26969h = 2;
                    Iterator it2 = binderC6681c2.f26968g.iterator();
                    while (it2.hasNext()) {
                        C6721m c6721m = ((C6717l) it2.next()).f27119a;
                        c6721m.getClass();
                        C6721m.f27126f.m3977b("Stopping RouteDiscovery.", new Object[0]);
                        c6721m.f27129c.clear();
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            C2770w c2770w = c6721m.f27131e;
                            if (((C12068C) c2770w.f9799o) == null) {
                                c2770w.f9799o = C12068C.m19245d((Context) c2770w.f9798n);
                            }
                            C12068C c12068c = (C12068C) c2770w.f9799o;
                            if (c12068c != null) {
                                c12068c.m19253j(c6721m);
                            }
                        } else {
                            new HandlerC5847e(Looper.getMainLooper(), 3).post(new RunnableC6709j(c6721m, i9 == true ? 1 : 0));
                        }
                    }
                    parcel2.writeNoException();
                } else {
                    if (i8 != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                }
                return true;
            default:
                C6701h c6701h = null;
                Bundle bundle = null;
                switch (i8) {
                    case 1:
                        Bundle bundle2 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        IBinder readStrongBinder = parcel.readStrongBinder();
                        if (readStrongBinder != null) {
                            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                            c6701h = queryLocalInterface instanceof C6701h ? (C6701h) queryLocalInterface : new C6701h(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", 2);
                        }
                        AbstractC6753u.m12045b(parcel);
                        BinderC6737q binderC6737q = (BinderC6737q) this;
                        C12104p m19329b = C12104p.m19329b(bundle2);
                        if (m19329b != null) {
                            HashMap hashMap = binderC6737q.f27159i;
                            if (!hashMap.containsKey(m19329b)) {
                                hashMap.put(m19329b, new HashSet());
                            }
                            ((Set) hashMap.get(m19329b)).add(new C6705i(c6701h));
                        }
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        Bundle bundle3 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        int readInt = parcel.readInt();
                        AbstractC6753u.m12045b(parcel);
                        BinderC6737q binderC6737q2 = (BinderC6737q) this;
                        C12104p m19329b2 = C12104p.m19329b(bundle3);
                        if (m19329b2 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                binderC6737q2.m12023R1(m19329b2, readInt);
                            } else {
                                new HandlerC5847e(Looper.getMainLooper(), 3).post(new RunnableC5244h(binderC6737q2, m19329b2, readInt, i11));
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        Bundle bundle4 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        BinderC6737q binderC6737q3 = (BinderC6737q) this;
                        C12104p m19329b3 = C12104p.m19329b(bundle4);
                        if (m19329b3 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                binderC6737q3.m12024S1(m19329b3);
                            } else {
                                new HandlerC5847e(Looper.getMainLooper(), 3).post(new RunnableC10201z(binderC6737q3, 8, m19329b3));
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        Bundle bundle5 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        int readInt2 = parcel.readInt();
                        AbstractC6753u.m12045b(parcel);
                        BinderC6737q binderC6737q4 = (BinderC6737q) this;
                        C12104p m19329b4 = C12104p.m19329b(bundle5);
                        if (m19329b4 != null) {
                            binderC6737q4.f27157g.getClass();
                            i9 = C12068C.m19250i(m19329b4, readInt2);
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(i9);
                        return true;
                    case 5:
                        String readString = parcel.readString();
                        AbstractC6753u.m12045b(parcel);
                        C1930b c1930b3 = BinderC6737q.f27156l;
                        c1930b3.m3977b("select route with routeId = %s", readString);
                        ((BinderC6737q) this).f27157g.getClass();
                        Iterator it3 = C12068C.m19247f().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                C12066A c12066a = (C12066A) it3.next();
                                if (c12066a.f50909c.equals(readString)) {
                                    c1930b3.m3977b("media route is found and selected", new Object[0]);
                                    C12068C.m19243b();
                                    C12068C.m19244c().m19345j(c12066a, 3);
                                }
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        ((BinderC6737q) this).f27157g.getClass();
                        C12068C.m19243b();
                        C12066A c12066a2 = C12068C.m19244c().f51097r;
                        if (c12066a2 == null) {
                            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                        }
                        C12068C.m19243b();
                        C12068C.m19244c().m19345j(c12066a2, 3);
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        ((BinderC6737q) this).f27157g.getClass();
                        C12068C.m19243b();
                        C12066A c12066a3 = C12068C.m19244c().f51097r;
                        if (c12066a3 == null) {
                            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                        }
                        boolean equals = C12068C.m19248g().f50909c.equals(c12066a3.f50909c);
                        parcel2.writeNoException();
                        int i12 = AbstractC6753u.f27176a;
                        parcel2.writeInt(equals ? 1 : 0);
                        return true;
                    case 8:
                        String readString2 = parcel.readString();
                        AbstractC6753u.m12045b(parcel);
                        ((BinderC6737q) this).f27157g.getClass();
                        Iterator it4 = C12068C.m19247f().iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                C12066A c12066a4 = (C12066A) it4.next();
                                if (c12066a4.f50909c.equals(readString2)) {
                                    bundle = c12066a4.f50924r;
                                }
                            }
                        }
                        parcel2.writeNoException();
                        if (bundle == null) {
                            parcel2.writeInt(0);
                        } else {
                            parcel2.writeInt(1);
                            bundle.writeToParcel(parcel2, 1);
                        }
                        return true;
                    case 9:
                        ((BinderC6737q) this).f27157g.getClass();
                        String str = C12068C.m19248g().f50909c;
                        parcel2.writeNoException();
                        parcel2.writeString(str);
                        return true;
                    case 10:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 11:
                        BinderC6737q binderC6737q5 = (BinderC6737q) this;
                        HashMap hashMap2 = binderC6737q5.f27159i;
                        Iterator it5 = hashMap2.values().iterator();
                        while (it5.hasNext()) {
                            Iterator it6 = ((Set) it5.next()).iterator();
                            while (it6.hasNext()) {
                                binderC6737q5.f27157g.m19253j((AbstractC12105q) it6.next());
                            }
                        }
                        hashMap2.clear();
                        parcel2.writeNoException();
                        return true;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        ((BinderC6737q) this).f27157g.getClass();
                        C12068C.m19243b();
                        C12112x m19244c = C12068C.m19244c();
                        C12066A c12066a5 = m19244c != null ? m19244c.f51098s : null;
                        if (c12066a5 != null && C12068C.m19248g().f50909c.equals(c12066a5.f50909c)) {
                            i10 = 1;
                        }
                        parcel2.writeNoException();
                        int i13 = AbstractC6753u.f27176a;
                        parcel2.writeInt(i10);
                        return true;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        int readInt3 = parcel.readInt();
                        AbstractC6753u.m12045b(parcel);
                        ((BinderC6737q) this).f27157g.getClass();
                        C12068C.m19251k(readInt3);
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
        }
    }
}
