package p125O4;

import com.anilili.data.model.SubtitleItem;
import p195W6.AbstractC5444k;

/* renamed from: O4.c */
/* loaded from: classes3.dex */
public final class C3363c {

    /* renamed from: a */
    public final SubtitleItem f12126a;

    /* renamed from: b */
    public final Integer f12127b;

    public C3363c(SubtitleItem subtitleItem, Integer num) {
        this.f12126a = subtitleItem;
        this.f12127b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3363c)) {
            return false;
        }
        C3363c c3363c = (C3363c) obj;
        return AbstractC5444k.m9023c(this.f12126a, c3363c.f12126a) && AbstractC5444k.m9023c(this.f12127b, c3363c.f12127b);
    }

    public final int hashCode() {
        int hashCode = this.f12126a.hashCode() * 31;
        Integer num = this.f12127b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "AttachedSubtitle(subtitle=" + this.f12126a + ", remainingDownloads=" + this.f12127b + ")";
    }
}
