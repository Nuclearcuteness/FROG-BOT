package p182V2;

import java.util.Arrays;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;

/* renamed from: V2.c */
/* loaded from: classes3.dex */
public final class C4894c implements InterfaceC4666Q {

    /* renamed from: a */
    public final byte[] f19578a;

    /* renamed from: b */
    public final String f19579b;

    /* renamed from: c */
    public final String f19580c;

    public C4894c(byte[] bArr, String str, String str2) {
        this.f19578a = bArr;
        this.f19579b = str;
        this.f19580c = str2;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        String str = this.f19579b;
        if (str != null) {
            c4664o.f18137a = str;
        }
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4894c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f19578a, ((C4894c) obj).f19578a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19578a);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f19579b + "\", url=\"" + this.f19580c + "\", rawMetadata.length=\"" + this.f19578a.length + "\"";
    }
}
