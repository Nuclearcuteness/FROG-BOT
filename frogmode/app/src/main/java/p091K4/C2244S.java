package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;

/* renamed from: K4.S */
/* loaded from: classes.dex */
public final class C2244S {

    /* renamed from: a */
    public final String f8140a = "https://mkissa.to";

    /* renamed from: b */
    public final String f8141b = "k7";

    /* renamed from: c */
    public final String f8142c = "mkissa";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2244S)) {
            return false;
        }
        C2244S c2244s = (C2244S) obj;
        c2244s.getClass();
        return this.f8140a.equals(c2244s.f8140a) && this.f8141b.equals(c2244s.f8141b) && this.f8142c.equals(c2244s.f8142c);
    }

    public final int hashCode() {
        return this.f8142c.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(1110903521, 31, this.f8140a), 31, this.f8141b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AllAnimeProtocolVersion(version=mkissa-dynamic-v1, buildId=, currentSourcesHash=f4662f4b7510b26795dd53ef824a0bf1740fbbc5d1273fab18222ac831bca8d0, legacySourcesHash=d405d0edd690624b66baba3068e0edc3ac90f1597d898a1ec8db4e5c43c00fec, cryptoMask=, currentApiOrigin=https://api.mkissa.net, legacyApi=https://api.allanime.day/api, apiReferer=https://youtu-chan.com/, apiOrigin=https://youtu-chan.com, playerReferer=https://allanime.day/, siteUrl=");
        sb.append(this.f8140a);
        sb.append(", contentLane=");
        sb.append(this.f8141b);
        sb.append(", keyGroup=");
        return AbstractC5147m.m8448s(sb, this.f8142c, ")");
    }
}
