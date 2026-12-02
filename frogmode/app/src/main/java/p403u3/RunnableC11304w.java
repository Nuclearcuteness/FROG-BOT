package p403u3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.C10375b;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p242c.C6442d;
import p386s1.C10872b;

/* renamed from: u3.w */
/* loaded from: classes3.dex */
public final class RunnableC11304w implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f48002m = 1;

    /* renamed from: n */
    public final /* synthetic */ C10375b f48003n;

    /* renamed from: o */
    public final /* synthetic */ String f48004o;

    /* renamed from: p */
    public final /* synthetic */ Bundle f48005p;

    /* renamed from: q */
    public final /* synthetic */ C10375b f48006q;

    /* renamed from: r */
    public final /* synthetic */ Object f48007r;

    public RunnableC11304w(C10375b c10375b, C10375b c10375b2, String str, IBinder iBinder, Bundle bundle) {
        this.f48006q = c10375b;
        this.f48003n = c10375b2;
        this.f48004o = str;
        this.f48007r = iBinder;
        this.f48005p = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48002m) {
            case 0:
                IBinder binder = ((Messenger) this.f48003n.f44270n).getBinder();
                C10375b c10375b = this.f48006q;
                C11297p c11297p = (C11297p) ((AbstractServiceC11307z) c10375b.f44270n).f48023q.get(binder);
                if (c11297p == null) {
                    Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f48004o);
                    return;
                }
                AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c10375b.f44270n;
                abstractServiceC11307z.getClass();
                HashMap hashMap = c11297p.f47994f;
                String str = this.f48004o;
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new ArrayList();
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    IBinder iBinder = (IBinder) this.f48007r;
                    Bundle bundle = this.f48005p;
                    if (!hasNext) {
                        list.add(new C10872b(iBinder, bundle));
                        hashMap.put(str, list);
                        C11296o c11296o = new C11296o(abstractServiceC11307z, str, c11297p, str, bundle);
                        abstractServiceC11307z.f48024r = c11297p;
                        if (bundle == null) {
                            c11296o.m18532a();
                        } else {
                            c11296o.f47984c = 1;
                            c11296o.m18532a();
                        }
                        abstractServiceC11307z.f48024r = null;
                        if (!c11296o.f47983b) {
                            throw new IllegalStateException(AbstractC0203L.m515p(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), c11297p.f47989a, " id=", str));
                        }
                        abstractServiceC11307z.f48024r = null;
                        return;
                    }
                    C10872b c10872b = (C10872b) it.next();
                    if (iBinder == c10872b.f46268a) {
                        Bundle bundle2 = (Bundle) c10872b.f46269b;
                        if (bundle == bundle2) {
                            return;
                        }
                        if (bundle == null) {
                            AbstractC3489c.m6427G(bundle2);
                            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle2 == null) {
                            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                            return;
                        }
                    }
                }
                break;
            default:
                IBinder binder2 = ((Messenger) this.f48003n.f44270n).getBinder();
                C10375b c10375b2 = this.f48006q;
                C11297p c11297p2 = (C11297p) ((AbstractServiceC11307z) c10375b2.f44270n).f48023q.get(binder2);
                Bundle bundle3 = this.f48005p;
                if (c11297p2 == null) {
                    Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f48004o + ", extras=" + bundle3);
                    return;
                }
                AbstractServiceC11307z abstractServiceC11307z2 = (AbstractServiceC11307z) c10375b2.f44270n;
                abstractServiceC11307z2.f48024r = c11297p2;
                if (bundle3 == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                ((C6442d) this.f48007r).m11053b(-1, null);
                abstractServiceC11307z2.f48024r = null;
                return;
        }
    }

    public RunnableC11304w(C10375b c10375b, C10375b c10375b2, String str, Bundle bundle, C6442d c6442d) {
        this.f48006q = c10375b;
        this.f48003n = c10375b2;
        this.f48004o = str;
        this.f48005p = bundle;
        this.f48007r = c6442d;
    }
}
