package p416w0;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import org.chromium.net.C10375b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p325l1.AbstractC9554b;

/* renamed from: w0.a */
/* loaded from: classes3.dex */
public final class C11708a {

    /* renamed from: a */
    public final XmlResourceParser f49545a;

    /* renamed from: b */
    public int f49546b = 0;

    /* renamed from: c */
    public final C10375b f49547c;

    public C11708a(XmlResourceParser xmlResourceParser) {
        this.f49545a = xmlResourceParser;
        C10375b c10375b = new C10375b(24);
        c10375b.f44270n = new float[64];
        this.f49547c = c10375b;
    }

    /* renamed from: a */
    public final float m18919a(TypedArray typedArray, String str, int i8, float f8) {
        if (AbstractC9554b.m15838d(this.f49545a, str)) {
            f8 = typedArray.getFloat(i8, f8);
        }
        m18920b(typedArray.getChangingConfigurations());
        return f8;
    }

    /* renamed from: b */
    public final void m18920b(int i8) {
        this.f49546b = i8 | this.f49546b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11708a)) {
            return false;
        }
        C11708a c11708a = (C11708a) obj;
        return AbstractC5444k.m9023c(this.f49545a, c11708a.f49545a) && this.f49546b == c11708a.f49546b;
    }

    public final int hashCode() {
        return (this.f49545a.hashCode() * 31) + this.f49546b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f49545a);
        sb.append(", config=");
        return AbstractC5147m.m8446q(sb, this.f49546b, ')');
    }
}
