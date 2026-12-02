package p396t3;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* renamed from: t3.U */
/* loaded from: classes3.dex */
public final class SurfaceHolderCallbackC11044U implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* renamed from: m */
    public final /* synthetic */ C11046V f46932m;

    public SurfaceHolderCallbackC11044U(C11046V c11046v) {
        this.f46932m = c11046v;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
        C11046V c11046v = this.f46932m;
        TextureView textureView = c11046v.f46937B;
        if (textureView == null || textureView.getSurfaceTexture() != surfaceTexture) {
            return;
        }
        c11046v.f46970z = new Surface(surfaceTexture);
        c11046v.m18106b1(new C11042T(this, 2));
        c11046v.m18131l1(i8, i9);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C11046V c11046v = this.f46932m;
        TextureView textureView = c11046v.f46937B;
        if (textureView != null && textureView.getSurfaceTexture() == surfaceTexture) {
            c11046v.f46970z = null;
            c11046v.m18106b1(new C11042T(this, 3));
            c11046v.m18131l1(0, 0);
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
        C11046V c11046v = this.f46932m;
        TextureView textureView = c11046v.f46937B;
        if (textureView == null || textureView.getSurfaceTexture() != surfaceTexture) {
            return;
        }
        c11046v.m18131l1(i8, i9);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) {
        C11046V c11046v = this.f46932m;
        if (c11046v.f46936A != surfaceHolder) {
            return;
        }
        c11046v.m18131l1(i9, i10);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C11046V c11046v = this.f46932m;
        if (c11046v.f46936A != surfaceHolder) {
            return;
        }
        c11046v.f46970z = surfaceHolder.getSurface();
        c11046v.m18106b1(new C11042T(this, 0));
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        c11046v.m18131l1(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C11046V c11046v = this.f46932m;
        if (c11046v.f46936A != surfaceHolder) {
            return;
        }
        c11046v.f46970z = null;
        c11046v.m18106b1(new C11042T(this, 1));
        c11046v.m18131l1(0, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
