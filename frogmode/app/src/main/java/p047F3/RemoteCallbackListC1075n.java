package p047F3;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import p195W6.AbstractC5444k;

/* renamed from: F3.n */
/* loaded from: classes3.dex */
public final class RemoteCallbackListC1075n extends RemoteCallbackList {

    /* renamed from: a */
    public final /* synthetic */ MultiInstanceInvalidationService f3801a;

    public RemoteCallbackListC1075n(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f3801a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        AbstractC5444k.m9028h((InterfaceC1069h) iInterface, "callback");
        AbstractC5444k.m9028h(obj, "cookie");
        this.f3801a.f25382n.remove((Integer) obj);
    }
}
