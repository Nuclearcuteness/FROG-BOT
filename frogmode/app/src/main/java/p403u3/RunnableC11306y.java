package p403u3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.chromium.net.C10375b;

/* renamed from: u3.y */
/* loaded from: classes3.dex */
public final class RunnableC11306y implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ C10375b f48013m;

    /* renamed from: n */
    public final /* synthetic */ int f48014n;

    /* renamed from: o */
    public final /* synthetic */ String f48015o;

    /* renamed from: p */
    public final /* synthetic */ int f48016p;

    /* renamed from: q */
    public final /* synthetic */ C10375b f48017q;

    public RunnableC11306y(C10375b c10375b, C10375b c10375b2, int i8, String str, int i9, Bundle bundle) {
        this.f48017q = c10375b;
        this.f48013m = c10375b2;
        this.f48014n = i8;
        this.f48015o = str;
        this.f48016p = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C11297p c11297p;
        C10375b c10375b = this.f48013m;
        IBinder binder = ((Messenger) c10375b.f44270n).getBinder();
        C10375b c10375b2 = this.f48017q;
        ((AbstractServiceC11307z) c10375b2.f44270n).f48023q.remove(binder);
        AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c10375b2.f44270n;
        Iterator it = abstractServiceC11307z.f48022p.iterator();
        while (true) {
            c11297p = null;
            if (!it.hasNext()) {
                break;
            }
            C11297p c11297p2 = (C11297p) it.next();
            if (c11297p2.f47991c == this.f48014n) {
                if (TextUtils.isEmpty(this.f48015o) || this.f48016p <= 0) {
                    c11297p = new C11297p((AbstractServiceC11307z) c10375b2.f44270n, c11297p2.f47989a, c11297p2.f47990b, c11297p2.f47991c, c10375b);
                }
                it.remove();
            }
        }
        if (c11297p == null) {
            c11297p = new C11297p((AbstractServiceC11307z) c10375b2.f44270n, this.f48015o, this.f48016p, this.f48014n, c10375b);
        }
        abstractServiceC11307z.f48023q.put(binder, c11297p);
        try {
            binder.linkToDeath(c11297p, 0);
        } catch (RemoteException unused) {
            Log.w("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
