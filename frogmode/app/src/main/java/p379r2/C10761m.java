package p379r2;

import android.media.MediaCodec;
import android.os.Build;
import p199X1.AbstractC5617G;
import p262e2.AbstractC6937d;

/* renamed from: r2.m */
/* loaded from: classes3.dex */
public class C10761m extends AbstractC6937d {

    /* renamed from: m */
    public final int f45753m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10761m(IllegalStateException illegalStateException, C10762n c10762n) {
        super(r0.toString(), illegalStateException);
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(c10762n == null ? null : c10762n.f45754a);
        boolean z8 = illegalStateException instanceof MediaCodec.CodecException;
        this.f45753m = Build.VERSION.SDK_INT >= 23 ? z8 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0 : AbstractC5617G.m9258C(z8 ? ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo() : null);
    }
}
