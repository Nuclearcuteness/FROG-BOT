package p344n2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p188W.AbstractC5147m;

/* renamed from: n2.s */
/* loaded from: classes3.dex */
public final class C10289s implements InterfaceC4666Q {

    /* renamed from: a */
    public final String f43930a;

    /* renamed from: b */
    public final String f43931b;

    /* renamed from: c */
    public final List f43932c;

    public C10289s(String str, String str2, List list) {
        this.f43930a = str;
        this.f43931b = str2;
        this.f43932c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final /* synthetic */ void mo7207a(C4664O c4664o) {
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
        if (obj != null && C10289s.class == obj.getClass()) {
            C10289s c10289s = (C10289s) obj;
            if (TextUtils.equals(this.f43930a, c10289s.f43930a) && TextUtils.equals(this.f43931b, c10289s.f43931b) && this.f43932c.equals(c10289s.f43932c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f43930a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f43931b;
        return this.f43932c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f43930a;
        sb.append(str != null ? AbstractC5147m.m8448s(AbstractC5147m.m8452w(" [", str, ", "), this.f43931b, "]") : "");
        return sb.toString();
    }
}
