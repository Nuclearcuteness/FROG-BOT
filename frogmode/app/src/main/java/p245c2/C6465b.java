package p245c2;

import org.chromium.net.UrlRequest;
import p199X1.C5625h;

/* renamed from: c2.b */
/* loaded from: classes3.dex */
public final class C6465b extends UrlRequest.StatusListener {

    /* renamed from: a */
    public final /* synthetic */ int[] f26010a;

    /* renamed from: b */
    public final /* synthetic */ C5625h f26011b;

    public C6465b(int[] iArr, C5625h c5625h) {
        this.f26010a = iArr;
        this.f26011b = c5625h;
    }

    @Override // org.chromium.net.UrlRequest.StatusListener
    public final void onStatus(int i8) {
        this.f26010a[0] = i8;
        this.f26011b.m9377g();
    }
}
