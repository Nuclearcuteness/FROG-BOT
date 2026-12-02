package p266e7;

import p195W6.AbstractC5444k;

/* renamed from: e7.h */
/* loaded from: classes3.dex */
public final class C7041h {

    /* renamed from: d */
    public static final C7041h f28371d;

    /* renamed from: a */
    public final boolean f28372a;

    /* renamed from: b */
    public final C7039f f28373b;

    /* renamed from: c */
    public final C7040g f28374c;

    static {
        C7039f c7039f = C7039f.f28368a;
        C7040g c7040g = C7040g.f28369b;
        f28371d = new C7041h(false, c7039f, c7040g);
        new C7041h(true, c7039f, c7040g);
    }

    public C7041h(boolean z8, C7039f c7039f, C7040g c7040g) {
        AbstractC5444k.m9028h(c7039f, "bytes");
        AbstractC5444k.m9028h(c7040g, "number");
        this.f28372a = z8;
        this.f28373b = c7039f;
        this.f28374c = c7040g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.f28372a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.f28373b.m12314a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.f28374c.m12315a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
