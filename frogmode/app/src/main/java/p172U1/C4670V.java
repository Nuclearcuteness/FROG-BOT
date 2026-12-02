package p172U1;

import java.io.IOException;
import p008B.AbstractC0203L;

/* renamed from: U1.V */
/* loaded from: classes3.dex */
public class C4670V extends IOException {

    /* renamed from: m */
    public final boolean f18242m;

    /* renamed from: n */
    public final int f18243n;

    public C4670V(String str, Exception exc, boolean z8, int i8) {
        super(str, exc);
        this.f18242m = z8;
        this.f18243n = i8;
    }

    /* renamed from: a */
    public static C4670V m7743a(RuntimeException runtimeException, String str) {
        return new C4670V(str, runtimeException, true, 1);
    }

    /* renamed from: b */
    public static C4670V m7744b(String str, Exception exc) {
        return new C4670V(str, exc, true, 4);
    }

    /* renamed from: c */
    public static C4670V m7745c(String str) {
        return new C4670V(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.f18242m);
        sb.append(", dataType=");
        return AbstractC0203L.m514o(sb, this.f18243n, "}");
    }
}
