package p125O4;

import android.os.Handler;
import com.anilili.playback.PlaybackService;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p164T1.C4481k;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p293h7.InterfaceC7631D;

/* renamed from: O4.n2 */
/* loaded from: classes3.dex */
public final class C3421n2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ PlaybackService f12362q;

    /* renamed from: r */
    public final /* synthetic */ String f12363r;

    /* renamed from: s */
    public final /* synthetic */ boolean f12364s;

    /* renamed from: t */
    public final /* synthetic */ String f12365t;

    /* renamed from: u */
    public final /* synthetic */ boolean f12366u;

    /* renamed from: v */
    public final /* synthetic */ C4481k f12367v;

    /* renamed from: w */
    public final /* synthetic */ C7402D f12368w;

    /* renamed from: x */
    public final /* synthetic */ C3411l2 f12369x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3421n2(PlaybackService playbackService, String str, boolean z8, String str2, boolean z9, C4481k c4481k, C7402D c7402d, C3411l2 c3411l2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12362q = playbackService;
        this.f12363r = str;
        this.f12364s = z8;
        this.f12365t = str2;
        this.f12366u = z9;
        this.f12367v = c4481k;
        this.f12368w = c7402d;
        this.f12369x = c3411l2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3421n2 c3421n2 = (C3421n2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3421n2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3411l2 c3411l2 = this.f12369x;
        return new C3421n2(this.f12362q, this.f12363r, this.f12364s, this.f12365t, this.f12366u, this.f12367v, this.f12368w, c3411l2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str2 = this.f12363r;
        final PlaybackService playbackService = this.f12362q;
        Boolean m11588h = PlaybackService.m11588h(playbackService, str2, true);
        final boolean booleanValue = m11588h != null ? m11588h.booleanValue() : true;
        if (!booleanValue) {
            C3057n0.f11008a.m5415e("PlaybackService cast address refused by the proxy; handing the receiver the direct address");
        }
        final boolean z8 = !booleanValue && this.f12364s && (str = this.f12365t) != null && AbstractC5444k.m9023c(PlaybackService.m11588h(playbackService, str, this.f12366u ^ true), Boolean.FALSE);
        Handler handler = playbackService.f26578I;
        final C3411l2 c3411l2 = this.f12369x;
        final C4481k c4481k = this.f12367v;
        final C7402D c7402d = this.f12368w;
        handler.post(new Runnable() { // from class: O4.m2
            @Override // java.lang.Runnable
            public final void run() {
                PlaybackService playbackService2 = PlaybackService.this;
                C4481k c4481k2 = c4481k;
                boolean z9 = z8;
                boolean z10 = booleanValue;
                C7402D c7402d2 = c7402d;
                C3411l2 c3411l22 = c3411l2;
                if (!playbackService2.f26576G || PlaybackService.f26566W == c4481k2) {
                    return;
                }
                if (z9) {
                    playbackService2.m11590i("gated=true proxyServing=false directRefused=true", "This source can only play on this device.");
                } else {
                    playbackService2.f26575F = z10;
                    playbackService2.m11593l(c7402d2, c4481k2, c3411l22);
                }
            }
        });
        return C0900B.f3255a;
    }
}
