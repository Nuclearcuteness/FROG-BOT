package p300i5;

import android.webkit.JavascriptInterface;
import p091K4.C2657w;
import p175U4.C4787l;
import p195W6.AbstractC5444k;
import p248c5.C6554s;
import p264e5.C6971Q;

/* renamed from: i5.M8 */
/* loaded from: classes3.dex */
public final class C7923M8 {

    /* renamed from: a */
    public final C7905L0 f32909a;

    /* renamed from: b */
    public final C6971Q f32910b;

    /* renamed from: c */
    public final C6554s f32911c;

    /* renamed from: d */
    public final C4787l f32912d;

    /* renamed from: e */
    public final C2657w f32913e;

    public C7923M8(C7905L0 c7905l0, C6971Q c6971q, C6554s c6554s, C4787l c4787l, C2657w c2657w) {
        this.f32909a = c7905l0;
        this.f32910b = c6971q;
        this.f32911c = c6554s;
        this.f32912d = c4787l;
        this.f32913e = c2657w;
    }

    @JavascriptInterface
    public final void onPlayerError(String str) {
        AbstractC5444k.m9028h(str, "message");
        this.f32913e.mo350c(str);
    }

    @JavascriptInterface
    public final void onQualityLevels(String str) {
        AbstractC5444k.m9028h(str, "report");
        this.f32911c.mo350c(str);
    }

    @JavascriptInterface
    public final void onResumeDialog(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "frame");
        this.f32912d.mo3i(str, Boolean.valueOf(z8));
    }

    @JavascriptInterface
    public final void onTick(double d8, double d9, boolean z8, boolean z9, double d10) {
        this.f32909a.mo8180b(Double.valueOf(d8), Double.valueOf(d9), Boolean.valueOf(z8), Boolean.valueOf(z9), Double.valueOf(d10));
    }

    @JavascriptInterface
    public final void onVideoAvailable() {
        this.f32910b.mo15a();
    }
}
