package p068H7;

import java.io.IOException;
import p005A4.AbstractC0165m;
import p188W.AbstractC5147m;

/* renamed from: H7.F */
/* loaded from: classes.dex */
public final class C1490F extends IOException {

    /* renamed from: m */
    public final int f5221m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1490F(int i8) {
        super("stream was reset: ".concat(AbstractC0165m.m387J(i8)));
        AbstractC5147m.m8455z(i8, "errorCode");
        this.f5221m = i8;
    }
}
