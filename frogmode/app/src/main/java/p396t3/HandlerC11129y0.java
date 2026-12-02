package p396t3;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import java.lang.ref.WeakReference;
import p248c5.AbstractC6537b;
import p403u3.C11272S;
import p403u3.C11291j;
import p403u3.C11294m;
import p403u3.C11295n;

/* renamed from: t3.y0 */
/* loaded from: classes3.dex */
public final class HandlerC11129y0 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ int f47378a = 0;

    /* renamed from: b */
    public Object f47379b;

    /* renamed from: c */
    public Object f47380c;

    public HandlerC11129y0(C11291j c11291j) {
        this.f47379b = new WeakReference(c11291j);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (this.f47378a) {
            case 1:
                WeakReference weakReference = (WeakReference) this.f47380c;
                if (weakReference == null) {
                    return;
                }
                Messenger messenger = (Messenger) weakReference.get();
                C11291j c11291j = (C11291j) ((WeakReference) this.f47379b).get();
                if (messenger == null || c11291j == null) {
                    return;
                }
                Bundle data = message.getData();
                C11272S.m18495F(data);
                try {
                    if (message.what != 3) {
                        Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                        return;
                    }
                    C11272S.m18495F(data.getBundle("data_options"));
                    C11272S.m18495F(data.getBundle("data_notify_children_changed_options"));
                    String string = data.getString("data_media_item_id");
                    AbstractC6537b.m11517v(data.getParcelableArrayList("data_media_item_list"), C11294m.CREATOR);
                    if (c11291j.f47976g != messenger) {
                        return;
                    }
                    if (string != null && c11291j.f47974e.get(string) != null) {
                        throw new ClassCastException();
                    }
                    if (C11295n.f47980b) {
                        Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + string);
                        return;
                    }
                    return;
                } catch (BadParcelableException unused) {
                    Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                    return;
                }
            default:
                super.handleMessage(message);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC11129y0(C11008B0 c11008b0, Looper looper) {
        super(looper);
        this.f47380c = c11008b0;
    }
}
