package p403u3;

import android.content.Context;
import android.service.media.MediaBrowserService;
import org.chromium.net.C10375b;

/* renamed from: u3.r */
/* loaded from: classes3.dex */
public class C11299r extends C11298q {

    /* renamed from: n */
    public final /* synthetic */ C11300s f47997n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11299r(C11300s c11300s, Context context) {
        super(c11300s, context);
        this.f47997n = c11300s;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        C10375b c10375b = new C10375b(19, result);
        AbstractServiceC11307z abstractServiceC11307z = this.f47997n.f47998r;
        abstractServiceC11307z.f48024r = abstractServiceC11307z.f48021o;
        c10375b.m16628Z(null);
        abstractServiceC11307z.f48024r = null;
    }
}
