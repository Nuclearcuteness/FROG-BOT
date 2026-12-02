package p003A2;

import java.io.IOException;
import p129P.AbstractC3489c;

/* renamed from: A2.h */
/* loaded from: classes3.dex */
public final class C0071h extends IOException {
    public C0071h(int i8) {
        this(i8, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0071h(int i8, long j8, long j9) {
        super(r0.toString());
        String str;
        StringBuilder sb = new StringBuilder("Illegal clipping: ");
        if (i8 != 0) {
            if (i8 == 1) {
                str = "not seekable to start";
            } else if (i8 != 2) {
                str = "unknown";
            } else {
                AbstractC3489c.m6426F((j8 == -9223372036854775807L || j9 == -9223372036854775807L) ? false : true);
                str = "start exceeds end. Start time: " + j8 + ", End time: " + j9;
            }
        } else {
            str = "invalid period count";
        }
        sb.append(str);
    }
}
