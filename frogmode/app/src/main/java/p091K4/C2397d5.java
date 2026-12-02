package p091K4;

import android.webkit.JavascriptInterface;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: K4.d5 */
/* loaded from: classes3.dex */
public final class C2397d5 {

    /* renamed from: a */
    public static final C2397d5 f8682a = new C2397d5();

    @JavascriptInterface
    public final void onResolved(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "url");
        AbstractC5444k.m9028h(str3, "playlistKey");
        C2481j5 c2481j5 = C2481j5.f8970a;
        if (AbstractC7049p.m12340O0(str2, ".m3u8", true)) {
            if (AbstractC7049p.m12354c1(str3)) {
                str3 = null;
            }
            C2481j5.m4706c(str, str2, "js", str3);
        }
    }
}
