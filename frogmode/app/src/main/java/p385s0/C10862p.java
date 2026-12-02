package p385s0;

import android.graphics.Canvas;
import android.graphics.Picture;
import p359p0.AbstractC10526e;

/* renamed from: s0.p */
/* loaded from: classes3.dex */
public final class C10862p extends Picture {

    /* renamed from: a */
    public final C10849c f46249a;

    public C10862p(C10849c c10849c) {
        this.f46249a = c10849c;
    }

    @Override // android.graphics.Picture
    public final Canvas beginRecording(int i8, int i9) {
        return new Canvas();
    }

    @Override // android.graphics.Picture
    public final void draw(Canvas canvas) {
        this.f46249a.m17473c(AbstractC10526e.m17020a(canvas), null);
    }

    @Override // android.graphics.Picture
    public final int getHeight() {
        return (int) (this.f46249a.f46148t & 4294967295L);
    }

    @Override // android.graphics.Picture
    public final int getWidth() {
        return (int) (this.f46249a.f46148t >> 32);
    }

    @Override // android.graphics.Picture
    public final boolean requiresHardwareAcceleration() {
        return true;
    }

    @Override // android.graphics.Picture
    public final void endRecording() {
    }
}
