package p125O4;

import android.app.ActivityManager;
import com.anilili.playback.PlaybackService;
import p017C.C0396I;
import p019C1.C0431a;
import p100L4.C2880c2;
import p100L4.EnumC2953y;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p320k5.C9278f0;
import p320k5.C9374p;
import p322k7.C9528m0;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12487h;
import p449z7.C12505z;

/* renamed from: O4.h2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3391h2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f12253m;

    /* renamed from: n */
    public final /* synthetic */ boolean f12254n;

    /* renamed from: o */
    public final /* synthetic */ Object f12255o;

    public /* synthetic */ C3391h2(String str, boolean z8) {
        this.f12253m = 2;
        this.f12255o = str;
        this.f12254n = z8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f12253m) {
            case 0:
                boolean z8 = this.f12254n;
                ActivityManager activityManager = (ActivityManager) this.f12255o;
                C0431a c0431a = PlaybackService.f26556M;
                return AbstractC3265D2.m5786Q((EnumC2953y) ((C9528m0) C2880c2.f10176T0.f40064m).getValue(), z8, activityManager.isLowRamDevice(), activityManager.getMemoryClass(), PlaybackService.f26560Q, PlaybackService.f26561R);
            case 1:
                return Boolean.valueOf(this.f12254n && ((C5130d0) ((C0396I) this.f12255o).f1344d.f1003b).m8389f() == 0);
            default:
                C12472F c12472f = new C12472F();
                c12472f.m19719i((String) this.f12255o);
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
                c12472f.m19715e("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                c12472f.m19715e("Accept-Language", "en-US,en;q=0.9");
                c12472f.m19715e("Referer", "https://www.xvideos.com/");
                if (this.f12254n) {
                    c12472f.m19713c(C12487h.f52655n);
                    c12472f.m19715e("Pragma", "no-cache");
                }
                C12476J m2010f = ((C12470D) C9278f0.f39115f.getValue()).m19710b(c12472f.m19712b()).m2010f();
                try {
                    if (!m2010f.m19739e()) {
                        throw new IllegalStateException(("Reality source returned HTTP " + m2010f.f52603p).toString());
                    }
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    C9374p c9374p = new C9374p(m19744m, ((C12505z) m2010f.f52600m.f5254b).f52740i);
                    m2010f.close();
                    return c9374p;
                } finally {
                }
        }
    }

    public /* synthetic */ C3391h2(boolean z8, Object obj, int i8) {
        this.f12253m = i8;
        this.f12254n = z8;
        this.f12255o = obj;
    }
}
