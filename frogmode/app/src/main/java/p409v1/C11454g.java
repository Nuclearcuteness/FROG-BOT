package p409v1;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* renamed from: v1.g */
/* loaded from: classes3.dex */
public final class C11454g implements InterfaceC11455h {

    /* renamed from: m */
    public final InputContentInfo f48624m;

    public C11454g(Object obj) {
        this.f48624m = (InputContentInfo) obj;
    }

    @Override // p409v1.InterfaceC11455h
    public final ClipDescription getDescription() {
        return this.f48624m.getDescription();
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: h */
    public final Object mo16232h() {
        return this.f48624m;
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: j */
    public final Uri mo16234j() {
        return this.f48624m.getContentUri();
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: k */
    public final void mo16235k() {
        this.f48624m.requestPermission();
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: l */
    public final Uri mo16236l() {
        return this.f48624m.getLinkUri();
    }

    public C11454g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f48624m = new InputContentInfo(uri, clipDescription, uri2);
    }
}
