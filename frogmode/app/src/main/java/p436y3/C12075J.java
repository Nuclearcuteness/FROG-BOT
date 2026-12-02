package p436y3;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import p303j.HandlerC8860d;

/* renamed from: y3.J */
/* loaded from: classes3.dex */
public final class C12075J implements IBinder.DeathRecipient {

    /* renamed from: a */
    public final Messenger f50940a;

    /* renamed from: b */
    public final HandlerC8860d f50941b;

    /* renamed from: c */
    public final Messenger f50942c;

    /* renamed from: f */
    public int f50945f;

    /* renamed from: g */
    public int f50946g;

    /* renamed from: i */
    public final /* synthetic */ ServiceConnectionC12080O f50948i;

    /* renamed from: d */
    public int f50943d = 1;

    /* renamed from: e */
    public int f50944e = 1;

    /* renamed from: h */
    public final SparseArray f50947h = new SparseArray();

    public C12075J(ServiceConnectionC12080O serviceConnectionC12080O, Messenger messenger) {
        this.f50948i = serviceConnectionC12080O;
        this.f50940a = messenger;
        HandlerC8860d handlerC8860d = new HandlerC8860d(this);
        this.f50941b = handlerC8860d;
        this.f50942c = new Messenger(handlerC8860d);
    }

    /* renamed from: a */
    public final void m19256a(int i8) {
        int i9 = this.f50943d;
        this.f50943d = i9 + 1;
        m19257b(5, i9, i8, null, null);
    }

    /* renamed from: b */
    public final boolean m19257b(int i8, int i9, int i10, Bundle bundle, Bundle bundle2) {
        Message obtain = Message.obtain();
        obtain.what = i8;
        obtain.arg1 = i9;
        obtain.arg2 = i10;
        obtain.obj = bundle;
        obtain.setData(bundle2);
        obtain.replyTo = this.f50942c;
        try {
            this.f50940a.send(obtain);
            return true;
        } catch (DeadObjectException unused) {
            return false;
        } catch (RemoteException e3) {
            if (i8 == 2) {
                return false;
            }
            Log.e("MediaRouteProviderProxy", "Could not send message to service.", e3);
            return false;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ServiceConnectionC12080O serviceConnectionC12080O = this.f50948i;
        serviceConnectionC12080O.f50971v.post(new RunnableC12074I(this, 1));
    }

    /* renamed from: c */
    public final void m19258c(int i8, int i9) {
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i9);
        int i10 = this.f50943d;
        this.f50943d = i10 + 1;
        m19257b(7, i10, i8, null, bundle);
    }

    /* renamed from: d */
    public final void m19259d(int i8, int i9) {
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i9);
        int i10 = this.f50943d;
        this.f50943d = i10 + 1;
        m19257b(8, i10, i8, null, bundle);
    }
}
