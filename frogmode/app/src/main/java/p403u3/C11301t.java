package p403u3;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import org.chromium.net.C10375b;

/* renamed from: u3.t */
/* loaded from: classes3.dex */
public final class C11301t extends C11299r {

    /* renamed from: o */
    public final /* synthetic */ C11302u f47999o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11301t(C11302u c11302u, Context context) {
        super(c11302u, context);
        this.f47999o = c11302u;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        C11272S.m18495F(bundle);
        C11302u c11302u = this.f47999o;
        AbstractServiceC11307z abstractServiceC11307z = c11302u.f48000s;
        C10375b c10375b = new C10375b(19, result);
        abstractServiceC11307z.f48024r = abstractServiceC11307z.f48021o;
        c10375b.m16628Z(null);
        abstractServiceC11307z.f48024r = null;
        c11302u.f48000s.f48024r = null;
    }
}
