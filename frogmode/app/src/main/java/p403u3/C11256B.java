package p403u3;

import android.content.Context;
import android.media.session.MediaController;
import android.os.RemoteException;
import android.support.v4.media.session.C6041e;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import p396t3.C11057a0;
import p396t3.ResultReceiverC11054Z;

/* renamed from: u3.B */
/* loaded from: classes3.dex */
public class C11256B {

    /* renamed from: a */
    public final MediaController f47879a;

    /* renamed from: b */
    public final Object f47880b = new Object();

    /* renamed from: c */
    public final ArrayList f47881c = new ArrayList();

    /* renamed from: d */
    public final HashMap f47882d = new HashMap();

    /* renamed from: e */
    public final C11271Q f47883e;

    public C11256B(Context context, C11271Q c11271q) {
        this.f47883e = c11271q;
        MediaController mediaController = new MediaController(context, c11271q.f47922n);
        this.f47879a = mediaController;
        if (c11271q.m18492a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ResultReceiverC11054Z(this));
        }
    }

    /* renamed from: a */
    public final void m18476a() {
        InterfaceC11289h m18492a = this.f47883e.m18492a();
        if (m18492a == null) {
            return;
        }
        ArrayList arrayList = this.f47881c;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C11057a0 c11057a0 = (C11057a0) obj;
            BinderC11255A binderC11255A = new BinderC11255A(c11057a0);
            this.f47882d.put(c11057a0, binderC11255A);
            c11057a0.f47003c = binderC11255A;
            try {
                m18492a.mo18486p1(binderC11255A);
                c11057a0.m18183i(13, null, null);
            } catch (RemoteException | SecurityException e3) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e3);
            }
        }
        arrayList.clear();
    }

    /* renamed from: b */
    public final void m18477b(C11057a0 c11057a0) {
        MediaController mediaController = this.f47879a;
        C6041e c6041e = c11057a0.f47001a;
        c6041e.getClass();
        mediaController.unregisterCallback(c6041e);
        synchronized (this.f47880b) {
            InterfaceC11289h m18492a = this.f47883e.m18492a();
            if (m18492a != null) {
                try {
                    BinderC11255A binderC11255A = (BinderC11255A) this.f47882d.remove(c11057a0);
                    if (binderC11255A != null) {
                        c11057a0.f47003c = null;
                        m18492a.mo18481S(binderC11255A);
                    }
                } catch (RemoteException | SecurityException e3) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e3);
                }
            } else {
                this.f47881c.remove(c11057a0);
            }
        }
    }
}
