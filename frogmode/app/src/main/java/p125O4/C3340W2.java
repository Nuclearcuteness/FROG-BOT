package p125O4;

import android.content.Context;
import android.os.Looper;
import com.anilili.playback.PlaybackService;
import java.util.ArrayList;
import p020C2.C0445e;
import p020C2.InterfaceC0447g;
import p195W6.AbstractC5444k;
import p279g2.C7448m;
import p279g2.InterfaceC7461s0;

/* renamed from: O4.W2 */
/* loaded from: classes3.dex */
public final class C3340W2 extends C7448m {
    public C3340W2(PlaybackService playbackService) {
        super(playbackService);
        this.f30674c = true;
    }

    @Override // p279g2.C7448m
    /* renamed from: c */
    public final void mo5932c(Context context, InterfaceC0447g interfaceC0447g, Looper looper, ArrayList arrayList) {
        AbstractC5444k.m9028h(looper, "outputLooper");
        super.mo5932c(context, new C0445e(21, interfaceC0447g), looper, arrayList);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            Object obj = arrayList.get(size2);
            AbstractC5444k.m9027g(obj, "get(...)");
            arrayList.set(size2, new C3336V2((InterfaceC7461s0) obj));
        }
    }
}
