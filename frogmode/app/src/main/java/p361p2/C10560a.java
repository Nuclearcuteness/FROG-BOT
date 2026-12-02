package p361p2;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import p003A2.C0047P;
import p037E2.C0726h;
import p037E2.C0727i;
import p199X1.AbstractC5617G;

/* renamed from: p2.a */
/* loaded from: classes3.dex */
public final class C10560a implements InterfaceC10579t {

    /* renamed from: m */
    public final /* synthetic */ C10562c f44736m;

    public C10560a(C10562c c10562c) {
        this.f44736m = c10562c;
    }

    @Override // p361p2.InterfaceC10579t
    /* renamed from: a */
    public final void mo16395a() {
        this.f44736m.f44754q.remove(this);
    }

    @Override // p361p2.InterfaceC10579t
    /* renamed from: c */
    public final boolean mo16396c(Uri uri, C0047P c0047p, boolean z8) {
        HashMap hashMap;
        C10561b c10561b;
        C10562c c10562c = this.f44736m;
        if (c10562c.f44761x == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            C10574o c10574o = c10562c.f44759v;
            String str = AbstractC5617G.f22445a;
            List list = c10574o.f44857e;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int size = list.size();
                hashMap = c10562c.f44753p;
                if (i8 >= size) {
                    break;
                }
                C10561b c10561b2 = (C10561b) hashMap.get(((C10573n) list.get(i8)).f44849a);
                if (c10561b2 != null && elapsedRealtime < c10561b2.f44744t) {
                    i9++;
                }
                i8++;
            }
            C0727i mo5260w = c10562c.f44752o.mo5260w(new C0726h(1, 0, c10562c.f44759v.f44857e.size(), i9), c0047p);
            if (mo5260w != null && mo5260w.f2552a == 2 && (c10561b = (C10561b) hashMap.get(uri)) != null) {
                C10561b.m17076a(c10561b, mo5260w.f2553b);
            }
        }
        return false;
    }
}
