package p403u3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import org.chromium.net.C10375b;
import p242c.C6442d;

/* renamed from: u3.x */
/* loaded from: classes3.dex */
public final class RunnableC11305x implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f48008m = 1;

    /* renamed from: n */
    public final /* synthetic */ C10375b f48009n;

    /* renamed from: o */
    public final /* synthetic */ String f48010o;

    /* renamed from: p */
    public final /* synthetic */ C6442d f48011p;

    /* renamed from: q */
    public final /* synthetic */ C10375b f48012q;

    public RunnableC11305x(C10375b c10375b, C10375b c10375b2, String str, C6442d c6442d) {
        this.f48012q = c10375b;
        this.f48009n = c10375b2;
        this.f48010o = str;
        this.f48011p = c6442d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48008m) {
            case 0:
                IBinder binder = ((Messenger) this.f48009n.f44270n).getBinder();
                C10375b c10375b = this.f48012q;
                C11297p c11297p = (C11297p) ((AbstractServiceC11307z) c10375b.f44270n).f48023q.get(binder);
                if (c11297p != null) {
                    AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c10375b.f44270n;
                    abstractServiceC11307z.getClass();
                    C6442d c6442d = this.f48011p;
                    abstractServiceC11307z.f48024r = c11297p;
                    if ((2 & 2) != 0) {
                        c6442d.m11053b(-1, null);
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("media_item", null);
                        c6442d.m11053b(0, bundle);
                    }
                    abstractServiceC11307z.f48024r = null;
                    break;
                } else {
                    Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f48010o);
                    break;
                }
            default:
                IBinder binder2 = ((Messenger) this.f48009n.f44270n).getBinder();
                C10375b c10375b2 = this.f48012q;
                C11297p c11297p2 = (C11297p) ((AbstractServiceC11307z) c10375b2.f44270n).f48023q.get(binder2);
                if (c11297p2 != null) {
                    AbstractServiceC11307z abstractServiceC11307z2 = (AbstractServiceC11307z) c10375b2.f44270n;
                    abstractServiceC11307z2.getClass();
                    C6442d c6442d2 = this.f48011p;
                    abstractServiceC11307z2.f48024r = c11297p2;
                    c6442d2.m11053b(-1, null);
                    abstractServiceC11307z2.f48024r = null;
                    break;
                } else {
                    Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f48010o);
                    break;
                }
        }
    }

    public RunnableC11305x(C10375b c10375b, C10375b c10375b2, String str, Bundle bundle, C6442d c6442d) {
        this.f48012q = c10375b;
        this.f48009n = c10375b2;
        this.f48010o = str;
        this.f48011p = c6442d;
    }
}
