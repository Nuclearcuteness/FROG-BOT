package p411v3;

import android.media.MediaMuxer;
import java.io.IOException;
import p301i6.AbstractC8318Q;
import p388s3.C10878c;
import p388s3.InterfaceC10876a;
import p388s3.InterfaceC10877b;

/* renamed from: v3.w */
/* loaded from: classes3.dex */
public final class C11531w implements InterfaceC10876a {

    /* renamed from: m */
    public final C11498e f49102m = new C11498e();

    @Override // p388s3.InterfaceC10876a
    /* renamed from: b */
    public final AbstractC8318Q mo5046b(int i8) {
        return this.f49102m.mo5046b(i8);
    }

    @Override // p388s3.InterfaceC10876a
    /* renamed from: e */
    public final InterfaceC10877b mo5048e(String str) {
        try {
            return new C11532x(new C11481Q(new MediaMuxer(str, 0)));
        } catch (IOException e3) {
            throw new C10878c("Error creating muxer", e3);
        }
    }
}
