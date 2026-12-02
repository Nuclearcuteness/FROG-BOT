package p385s0;

import android.media.ImageReader;
import p293h7.C7691l;

/* renamed from: s0.o */
/* loaded from: classes3.dex */
public final class C10861o implements ImageReader.OnImageAvailableListener {

    /* renamed from: a */
    public final /* synthetic */ C7691l f46248a;

    public C10861o(C7691l c7691l) {
        this.f46248a = c7691l;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        this.f46248a.mo623k(imageReader.acquireLatestImage());
    }
}
