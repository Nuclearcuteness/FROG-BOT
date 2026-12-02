package p328l4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;
import p093K6.InterfaceC2717d;
import p132P3.C3509q;
import p136P7.C3588j;
import p247c4.AbstractC6513v;
import p299i4.C7793p;
import p299i4.EnumC7783f;
import p380r4.C10786m;
import p412v4.AbstractC11539e;

/* renamed from: l4.c */
/* loaded from: classes3.dex */
public final class C9577c implements InterfaceC9581g {

    /* renamed from: a */
    public final /* synthetic */ int f40381a;

    /* renamed from: b */
    public final C10786m f40382b;

    /* renamed from: c */
    public final Object f40383c;

    public /* synthetic */ C9577c(Object obj, C10786m c10786m, int i8) {
        this.f40381a = i8;
        this.f40383c = obj;
        this.f40382b = c10786m;
    }

    @Override // p328l4.InterfaceC9581g
    /* renamed from: a */
    public final Object mo15889a(InterfaceC2717d interfaceC2717d) {
        C10786m c10786m = this.f40382b;
        Object obj = this.f40383c;
        switch (this.f40381a) {
            case 0:
                return new C9578d(new BitmapDrawable(c10786m.f45933a.getResources(), (Bitmap) obj), false, EnumC7783f.f31900n);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    C3588j c3588j = new C3588j();
                    c3588j.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = c10786m.f45933a;
                    return new C9587m(new C7793p(c3588j, null), null, EnumC7783f.f31900n);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Drawable drawable = (Drawable) obj;
                Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                boolean z8 = (drawable instanceof VectorDrawable) || (drawable instanceof C3509q);
                if (z8) {
                    drawable = new BitmapDrawable(c10786m.f45933a.getResources(), AbstractC6513v.m11429x(drawable, c10786m.f45934b, c10786m.f45936d, c10786m.f45937e, c10786m.f45938f));
                }
                return new C9578d(drawable, z8, EnumC7783f.f31900n);
        }
    }
}
