package p266e7;

import p008B.AbstractC0203L;
import p244c1.AbstractC6456k;

/* renamed from: e7.f */
/* loaded from: classes3.dex */
public final class C7039f {

    /* renamed from: a */
    public static final C7039f f28368a;

    static {
        C7039f c7039f = new C7039f();
        if (!AbstractC6456k.m11125g("  ") && !AbstractC6456k.m11125g("") && !AbstractC6456k.m11125g("")) {
            AbstractC6456k.m11125g("");
        }
        f28368a = c7039f;
    }

    /* renamed from: a */
    public final void m12314a(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("bytesPerLine = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        AbstractC0203L.m525z(sb, str, "bytePrefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append("");
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        m12314a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
