package p137Q0;

import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;

/* renamed from: Q0.w */
/* loaded from: classes.dex */
public final class C3642w {

    /* renamed from: b */
    public static final C3642w f13206b = new C3642w(false);

    /* renamed from: a */
    public final boolean f13207a;

    public C3642w() {
        this.f13207a = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3642w) {
            return this.f13207a == ((C3642w) obj).f13207a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f13207a) * 31;
    }

    public final String toString() {
        return AbstractC7166j.m12520n(", emojiSupportMatch=EmojiSupportMatch.Default)", new StringBuilder("PlatformParagraphStyle(includeFontPadding="), this.f13207a);
    }

    public C3642w(boolean z8) {
        this.f13207a = z8;
    }
}
