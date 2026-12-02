package p328l4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import p195W6.AbstractC5444k;
import p380r4.C10786m;
import p412v4.AbstractC11539e;

/* renamed from: l4.a */
/* loaded from: classes.dex */
public final class C9575a implements InterfaceC9580f {

    /* renamed from: a */
    public final /* synthetic */ int f40377a;

    public /* synthetic */ C9575a(int i8) {
        this.f40377a = i8;
    }

    @Override // p328l4.InterfaceC9580f
    /* renamed from: a */
    public final InterfaceC9581g mo15888a(Object obj, C10786m c10786m) {
        switch (this.f40377a) {
            case 0:
                Uri uri = (Uri) obj;
                if (AbstractC11539e.m18815c(uri)) {
                    return new C9576b(uri, c10786m, 0);
                }
                return null;
            case 1:
                return new C9577c((Bitmap) obj, c10786m, 0);
            case 2:
                return new C9577c((ByteBuffer) obj, c10786m, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (AbstractC5444k.m9023c(uri2.getScheme(), "content")) {
                    return new C9576b(uri2, c10786m, 1);
                }
                return null;
            case 4:
                return new C9577c((Drawable) obj, c10786m, 2);
            case 5:
                return new C9582h((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (AbstractC5444k.m9023c(uri3.getScheme(), "android.resource")) {
                    return new C9576b(uri3, c10786m, 2);
                }
                return null;
        }
    }
}
