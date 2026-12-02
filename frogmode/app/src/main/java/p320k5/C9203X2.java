package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: k5.X2 */
/* loaded from: classes3.dex */
public final class C9203X2 {
    public static final C9194W2 Companion = new C9194W2();

    /* renamed from: d */
    public static final InterfaceC0908g[] f38787d = {null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C6365P(28))};

    /* renamed from: a */
    public final String f38788a;

    /* renamed from: b */
    public final String f38789b;

    /* renamed from: c */
    public final List f38790c;

    public /* synthetic */ C9203X2(int i8, String str, String str2, List list) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C9185V2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f38788a = str;
        this.f38789b = str2;
        if ((i8 & 4) == 0) {
            this.f38790c = C1157z.f3959m;
        } else {
            this.f38790c = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* renamed from: a */
    public static C9203X2 m15362a(C9203X2 c9203x2, String str, ArrayList arrayList, int i8) {
        String str2 = c9203x2.f38788a;
        if ((i8 & 2) != 0) {
            str = c9203x2.f38789b;
        }
        ArrayList arrayList2 = arrayList;
        if ((i8 & 4) != 0) {
            arrayList2 = c9203x2.f38790c;
        }
        c9203x2.getClass();
        AbstractC5444k.m9028h(str2, "id");
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(arrayList2, "songs");
        return new C9203X2(str2, str, arrayList2);
    }

    /* renamed from: b */
    public final C9132P2 m15363b() {
        String str;
        C9466z1 c9466z1 = C9466z1.f39967a;
        String str2 = "playlist:" + this.f38788a;
        List list = this.f38790c;
        Iterator it = list.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = ((C9137P7) it.next()).f38384a.f38361l;
            if (str3.length() > 0) {
                str = str3;
            }
        } while (str == null);
        if (str == null) {
            str = "";
        }
        return C9466z1.m15708h(str2, this.f38789b, "MY PLAYLIST", "", str, "", "My playlists", 0, list.size(), null, 640);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9203X2)) {
            return false;
        }
        C9203X2 c9203x2 = (C9203X2) obj;
        return AbstractC5444k.m9023c(this.f38788a, c9203x2.f38788a) && AbstractC5444k.m9023c(this.f38789b, c9203x2.f38789b) && AbstractC5444k.m9023c(this.f38790c, c9203x2.f38790c);
    }

    public final int hashCode() {
        return this.f38790c.hashCode() + AbstractC0203L.m503d(this.f38788a.hashCode() * 31, 31, this.f38789b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListeningPlaylist(id=");
        sb.append(this.f38788a);
        sb.append(", name=");
        sb.append(this.f38789b);
        sb.append(", songs=");
        return AbstractC0165m.m379B(sb, this.f38790c, ")");
    }

    public C9203X2(String str, String str2, List list) {
        AbstractC5444k.m9028h(list, "songs");
        this.f38788a = str;
        this.f38789b = str2;
        this.f38790c = list;
    }
}
