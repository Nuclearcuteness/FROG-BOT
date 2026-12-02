package p068H7;

import java.io.IOException;
import p008B.AbstractC0203L;

/* renamed from: H7.t */
/* loaded from: classes.dex */
public abstract class AbstractC1510t {
    /* renamed from: a */
    public static int m3240a(int i8, int i9, int i10) {
        if ((i9 & 8) != 0) {
            i8--;
        }
        if (i10 <= i8) {
            return i8 - i10;
        }
        throw new IOException(AbstractC0203L.m509j(i10, i8, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
