package p266e7;

import p008B.AbstractC0203L;
import p244c1.AbstractC6456k;

/* renamed from: e7.g */
/* loaded from: classes3.dex */
public final class C7040g {

    /* renamed from: b */
    public static final C7040g f28369b = new C7040g();

    /* renamed from: a */
    public final boolean f28370a = true;

    public C7040g() {
        if (AbstractC6456k.m11125g("")) {
            return;
        }
        AbstractC6456k.m11125g("");
    }

    /* renamed from: a */
    public final void m12315a(StringBuilder sb, String str) {
        AbstractC0203L.m525z(sb, str, "prefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        m12315a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
