package p403u3;

import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import org.chromium.net.C10375b;
import p384s.C10825e;

/* renamed from: u3.o */
/* loaded from: classes3.dex */
public final class C11296o {

    /* renamed from: a */
    public final Object f47982a;

    /* renamed from: b */
    public boolean f47983b;

    /* renamed from: c */
    public int f47984c;

    /* renamed from: d */
    public final /* synthetic */ C11297p f47985d;

    /* renamed from: e */
    public final /* synthetic */ String f47986e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f47987f;

    /* renamed from: g */
    public final /* synthetic */ AbstractServiceC11307z f47988g;

    public C11296o(AbstractServiceC11307z abstractServiceC11307z, Object obj, C11297p c11297p, String str, Bundle bundle) {
        this.f47988g = abstractServiceC11307z;
        this.f47985d = c11297p;
        this.f47986e = str;
        this.f47987f = bundle;
        this.f47982a = obj;
    }

    /* renamed from: a */
    public final void m18532a() {
        if (this.f47983b) {
            throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f47982a);
        }
        this.f47983b = true;
        C10825e c10825e = this.f47988g.f48023q;
        C11297p c11297p = this.f47985d;
        C10375b c10375b = c11297p.f47993e;
        c10375b.getClass();
        Object obj = c10825e.get(((Messenger) c10375b.f44270n).getBinder());
        String str = c11297p.f47989a;
        String str2 = this.f47986e;
        if (obj != c11297p) {
            if (AbstractServiceC11307z.f48018u) {
                Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
                return;
            }
            return;
        }
        int i8 = 1 & this.f47984c;
        Bundle bundle = this.f47987f;
        if (i8 != 0) {
            boolean z8 = AbstractServiceC11307z.f48018u;
        }
        try {
            c10375b.m16618M(str2, null, bundle);
        } catch (RemoteException unused) {
            Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
        }
    }
}
