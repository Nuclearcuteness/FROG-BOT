package p109M4;

import java.io.File;
import p195W6.AbstractC5444k;

/* renamed from: M4.A */
/* loaded from: classes3.dex */
public final class C3002A {

    /* renamed from: a */
    public final File f10834a;

    /* renamed from: b */
    public final String f10835b;

    public C3002A(File file, String str) {
        this.f10834a = file;
        this.f10835b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3002A)) {
            return false;
        }
        C3002A c3002a = (C3002A) obj;
        return AbstractC5444k.m9023c(this.f10834a, c3002a.f10834a) && AbstractC5444k.m9023c(this.f10835b, c3002a.f10835b);
    }

    public final int hashCode() {
        return this.f10835b.hashCode() + (this.f10834a.hashCode() * 31);
    }

    public final String toString() {
        return "DiagnosticScreenshot(file=" + this.f10834a + ", contentType=" + this.f10835b + ")";
    }
}
