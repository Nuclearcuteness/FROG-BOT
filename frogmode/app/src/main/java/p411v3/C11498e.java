package p411v3;

import android.media.MediaMuxer;
import java.io.IOException;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p388s3.C10878c;
import p388s3.InterfaceC10876a;
import p388s3.InterfaceC10877b;

/* renamed from: v3.e */
/* loaded from: classes3.dex */
public final class C11498e implements InterfaceC10876a {

    /* renamed from: m */
    public static final C11498e f48843m = new C11498e();

    @Override // p388s3.InterfaceC10876a
    /* renamed from: b */
    public AbstractC8318Q mo5046b(int i8) {
        if (i8 == 2) {
            return C11481Q.f48777s;
        }
        if (i8 == 1) {
            return C11481Q.f48778t;
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p388s3.InterfaceC10876a
    /* renamed from: e */
    public InterfaceC10877b mo5048e(String str) {
        try {
            return new C11481Q(new MediaMuxer(str, 0));
        } catch (IOException e3) {
            throw new C10878c("Error creating muxer", e3);
        }
    }
}
