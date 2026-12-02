package p403u3;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import android.support.v4.media.C6030c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p133P4.RunnableC3522m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5625h;
import p301i6.AbstractC8323W;
import p396t3.AbstractC11085j1;
import p396t3.AbstractC11107r;
import p396t3.C11108r0;
import p396t3.C11114t0;
import p396t3.ServiceC11036P0;

/* renamed from: u3.q */
/* loaded from: classes3.dex */
public class C11298q extends MediaBrowserService {

    /* renamed from: m */
    public final /* synthetic */ C0064d0 f47996m;

    public C11298q(C0064d0 c0064d0, Context context) {
        this.f47996m = c0064d0;
        attachBaseContext(context);
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i8, Bundle bundle) {
        Bundle bundle2;
        int i9;
        C6030c c6030c;
        C6030c c6030c2;
        C11272S.m18495F(bundle);
        Bundle bundle3 = bundle == null ? null : new Bundle(bundle);
        C0064d0 c0064d0 = this.f47996m;
        AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c0064d0.f166q;
        if (bundle3 == null || bundle3.getInt("extra_client_version", 0) == 0) {
            bundle2 = null;
            i9 = -1;
        } else {
            bundle3.remove("extra_client_version");
            c0064d0.f165p = new Messenger(abstractServiceC11307z.f48025s);
            bundle2 = new Bundle();
            bundle2.putInt("extra_service_version", 2);
            bundle2.putBinder("extra_messenger", ((Messenger) c0064d0.f165p).getBinder());
            C11271Q c11271q = abstractServiceC11307z.f48026t;
            if (c11271q != null) {
                InterfaceC11289h m18492a = c11271q.m18492a();
                bundle2.putBinder("extra_session_binder", m18492a == null ? null : m18492a.asBinder());
            } else {
                ((ArrayList) c0064d0.f163n).add(bundle2);
            }
            int i10 = bundle3.getInt("extra_calling_pid", -1);
            bundle3.remove("extra_calling_pid");
            i9 = i10;
        }
        C11297p c11297p = new C11297p((AbstractServiceC11307z) c0064d0.f166q, str, i9, i8, null);
        abstractServiceC11307z.f48024r = c11297p;
        ServiceC11036P0 serviceC11036P0 = (ServiceC11036P0) abstractServiceC11307z;
        C0064d0 c0064d02 = serviceC11036P0.f48019m;
        c0064d02.getClass();
        C11274U mo220p = c0064d02.mo220p();
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        boolean m18524b = serviceC11036P0.f46914v.m18524b(mo220p);
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        Math.max(0, bundle3.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
        C11114t0 c11114t0 = new C11114t0(mo220p, 0, 0, m18524b, null, bundle3);
        AtomicReference atomicReference = new AtomicReference();
        C5625h c5625h = new C5625h();
        AbstractC5617G.m9285b0(serviceC11036P0.f46915w.f46799l, new RunnableC3522m(serviceC11036P0, atomicReference, c11114t0, c5625h, 7));
        try {
            c5625h.m9371a();
            C11108r0 c11108r0 = (C11108r0) atomicReference.get();
            c11108r0.getClass();
            serviceC11036P0.f46916x.m205a(mo220p, c11114t0, c11108r0.f47279a, c11108r0.f47280b);
            c6030c = AbstractC11085j1.f47147a;
        } catch (InterruptedException e3) {
            AbstractC5622e.m9358e("MSSLegacyStub", "Couldn't get a result from onConnect", e3);
            c6030c = null;
        }
        abstractServiceC11307z.f48024r = null;
        if (c6030c == null) {
            c6030c2 = null;
        } else {
            if (((Messenger) c0064d0.f165p) != null) {
                abstractServiceC11307z.f48022p.add(c11297p);
            }
            Bundle bundle4 = c6030c.f24044b;
            if (bundle2 == null) {
                bundle2 = bundle4;
            } else if (bundle4 != null) {
                bundle2.putAll(bundle4);
            }
            c6030c2 = new C6030c(bundle2);
        }
        if (c6030c2 == null) {
            return null;
        }
        return new MediaBrowserService.BrowserRoot("androidx.media3.session.MediaLibraryService", c6030c2.f24044b);
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        C10375b c10375b = new C10375b(19, result);
        C0064d0 c0064d0 = this.f47996m;
        c0064d0.getClass();
        AbstractServiceC11307z abstractServiceC11307z = (AbstractServiceC11307z) c0064d0.f166q;
        abstractServiceC11307z.f48024r = abstractServiceC11307z.f48021o;
        c10375b.m16628Z(Build.VERSION.SDK_INT >= 24 ? null : Collections.EMPTY_LIST);
        abstractServiceC11307z.f48024r = null;
    }
}
