package p091K4;

import java.util.ArrayList;
import p008B.AbstractC0203L;

/* renamed from: K4.eb */
/* loaded from: classes3.dex */
public final class C2417eb {

    /* renamed from: a */
    public final String f8755a;

    /* renamed from: b */
    public final String f8756b;

    /* renamed from: c */
    public final String f8757c;

    /* renamed from: d */
    public final String f8758d;

    /* renamed from: e */
    public final ArrayList f8759e;

    /* renamed from: f */
    public final int f8760f;

    public C2417eb(String str, String str2, String str3, String str4, ArrayList arrayList, int i8) {
        this.f8755a = str;
        this.f8756b = str2;
        this.f8757c = str3;
        this.f8758d = str4;
        this.f8759e = arrayList;
        this.f8760f = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2417eb)) {
            return false;
        }
        C2417eb c2417eb = (C2417eb) obj;
        return this.f8755a.equals(c2417eb.f8755a) && this.f8756b.equals(c2417eb.f8756b) && this.f8757c.equals(c2417eb.f8757c) && this.f8758d.equals(c2417eb.f8758d) && this.f8759e.equals(c2417eb.f8759e) && this.f8760f == c2417eb.f8760f;
    }

    public final int hashCode() {
        return ((this.f8759e.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f8755a.hashCode() * 31, 31, this.f8756b), 31, this.f8757c), 31, this.f8758d)) * 31) + this.f8760f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RiftHost(id=");
        sb.append(this.f8755a);
        sb.append(", provider=");
        sb.append(this.f8756b);
        sb.append(", server=");
        sb.append(this.f8757c);
        sb.append(", audio=");
        sb.append(this.f8758d);
        sb.append(", qualities=");
        sb.append(this.f8759e);
        sb.append(", rank=");
        return AbstractC0203L.m514o(sb, this.f8760f, ")");
    }
}
