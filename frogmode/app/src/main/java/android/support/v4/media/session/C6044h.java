package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.util.Log;
import androidx.mediarouter.app.C6266p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: android.support.v4.media.session.h */
/* loaded from: classes3.dex */
public class C6044h {

    /* renamed from: a */
    public final MediaController f24090a;

    /* renamed from: b */
    public final Object f24091b = new Object();

    /* renamed from: c */
    public final ArrayList f24092c = new ArrayList();

    /* renamed from: d */
    public final HashMap f24093d = new HashMap();

    /* renamed from: e */
    public final MediaSessionCompat$Token f24094e;

    public C6044h(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f24094e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.f24057n);
        this.f24090a = mediaController;
        if (mediaSessionCompat$Token.m9952a() == null) {
            ResultReceiverC6036x50fd9e4a resultReceiverC6036x50fd9e4a = new ResultReceiverC6036x50fd9e4a(null);
            resultReceiverC6036x50fd9e4a.f24052m = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, resultReceiverC6036x50fd9e4a);
        }
    }

    /* renamed from: a */
    public final void m10010a() {
        MediaSessionCompat$Token mediaSessionCompat$Token = this.f24094e;
        if (mediaSessionCompat$Token.m9952a() == null) {
            return;
        }
        ArrayList arrayList = this.f24092c;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C6266p c6266p = (C6266p) obj;
            BinderC6043g binderC6043g = new BinderC6043g(c6266p);
            this.f24093d.put(c6266p, binderC6043g);
            c6266p.f25167c = binderC6043g;
            try {
                mediaSessionCompat$Token.m9952a().mo9963C(binderC6043g);
                c6266p.m10667e(13, null, null);
            } catch (RemoteException e3) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e3);
            }
        }
        arrayList.clear();
    }

    /* renamed from: b */
    public final void m10011b(C6266p c6266p) {
        this.f24090a.unregisterCallback(c6266p.f25165a);
        synchronized (this.f24091b) {
            if (this.f24094e.m9952a() != null) {
                try {
                    BinderC6043g binderC6043g = (BinderC6043g) this.f24093d.remove(c6266p);
                    if (binderC6043g != null) {
                        c6266p.f25167c = null;
                        this.f24094e.m9952a().mo9965S0(binderC6043g);
                    }
                } catch (RemoteException e3) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e3);
                }
            } else {
                this.f24092c.remove(c6266p);
            }
        }
    }
}
